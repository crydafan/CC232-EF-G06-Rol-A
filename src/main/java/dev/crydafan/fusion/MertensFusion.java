package dev.crydafan.fusion;

import dev.crydafan.ppm.PpmImage;

public class MertensFusion {
    private static final double SIGMA = 0.2;
    private static final double TWO_SIGMA_SQ = 2.0 * SIGMA * SIGMA;

    public static final class FusionOutput {
        public final PpmImage fusedImage;
        public final PpmImage meanImage;
        public final double[] quality;
        public final int width;
        public final int height;
        public final double minQuality;
        public final double maxQuality;
        public final long saturatedFused;
        public final long saturatedMean;

        public FusionOutput(
                PpmImage fusedImage,
                PpmImage meanImage,
                double[] quality,
                int width,
                int height,
                double minQuality,
                double maxQuality,
                long saturatedFused,
                long saturatedMean) {
            this.fusedImage = fusedImage;
            this.meanImage = meanImage;
            this.quality = quality;
            this.width = width;
            this.height = height;
            this.minQuality = minQuality;
            this.maxQuality = maxQuality;
            this.saturatedFused = saturatedFused;
            this.saturatedMean = saturatedMean;
        }
    }

    static double[] toGrayscale(PpmImage img) {
        int w = img.width;
        int h = img.height;
        double[] gray = new double[w * h];
        PpmImage.ImagePlane rPlane = img.getPlane(PpmImage.Plane.RED);
        PpmImage.ImagePlane gPlane = img.getPlane(PpmImage.Plane.GREEN);
        PpmImage.ImagePlane bPlane = img.getPlane(PpmImage.Plane.BLUE);
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                double r = rPlane.getPixel(y, x) / 255.0;
                double g = gPlane.getPixel(y, x) / 255.0;
                double b = bPlane.getPixel(y, x) / 255.0;
                gray[y * w + x] = 0.299 * r + 0.587 * g + 0.114 * b;
            }
        }
        return gray;
    }

    static double[] computeWeights(PpmImage img, double[] gray) {
        int w = img.width;
        int h = img.height;
        double[] weights = new double[w * h];
        PpmImage.ImagePlane rPlane = img.getPlane(PpmImage.Plane.RED);
        PpmImage.ImagePlane gPlane = img.getPlane(PpmImage.Plane.GREEN);
        PpmImage.ImagePlane bPlane = img.getPlane(PpmImage.Plane.BLUE);
        for (int y = 0; y < h; y++) {
            int yUp = Math.max(0, y - 1);
            int yDown = Math.min(h - 1, y + 1);
            for (int x = 0; x < w; x++) {
                int xLeft = Math.max(0, x - 1);
                int xRight = Math.min(w - 1, x + 1);
                int idx = y * w + x;

                double lap = gray[y * w + xLeft] + gray[y * w + xRight]
                        + gray[yUp * w + x] + gray[yDown * w + x]
                        - 4.0 * gray[idx];
                double contrast = Math.abs(lap);

                double r = rPlane.getPixel(y, x) / 255.0;
                double g = gPlane.getPixel(y, x) / 255.0;
                double b = bPlane.getPixel(y, x) / 255.0;

                double mu = (r + g + b) / 3.0;
                double dr = r - mu;
                double dg = g - mu;
                double db = b - mu;
                double saturation = Math.sqrt((dr * dr + dg * dg + db * db) / 3.0);

                double er = Math.exp(-((r - 0.5) * (r - 0.5)) / TWO_SIGMA_SQ);
                double eg = Math.exp(-((g - 0.5) * (g - 0.5)) / TWO_SIGMA_SQ);
                double eb = Math.exp(-((b - 0.5) * (b - 0.5)) / TWO_SIGMA_SQ);
                double exposure = er * eg * eb;

                weights[idx] = contrast * saturation * exposure;
            }
        }
        return weights;
    }
}
