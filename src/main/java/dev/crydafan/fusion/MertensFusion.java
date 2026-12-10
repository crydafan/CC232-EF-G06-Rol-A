package dev.crydafan.fusion;

import dev.crydafan.ppm.PpmImage;

public class MertensFusion {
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
}
