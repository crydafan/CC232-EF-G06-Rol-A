package dev.crydafan;

import dev.crydafan.fusion.BalancedRegions;
import dev.crydafan.fusion.ExposureStack;
import dev.crydafan.fusion.MertensFusion;
import dev.crydafan.fusion.RegionOrder;
import dev.crydafan.fusion.RegionQueue;
import dev.crydafan.ppm.PpmImage;

public class Tests {
    public static void main(String[] args) {
        testExposureStack();
        testMertensIdentity();
        testRegionQueue();
        testRegionOrder();
        testBalancedRegions();
        System.out.println("ROL_A_TESTS_OK");
    }

    private static void testExposureStack() {
        ExposureStack stack = new ExposureStack();
        check(stack.capacity() == 1, "capacidad inicial debe ser 1");
        for (int i = 0; i < 5; i++) {
            stack.appendFrame(new PpmImage(2, 2));
        }
        check(stack.size() == 5, "size esperado 5");
        check(stack.capacity() == 8, "capacidad esperada 8 tras crecimiento geométrico");
        check(stack.resizeCount() == 3, "resizes esperados 3 (1->2->4->8)");
    }

    private static void testMertensIdentity() {
        ExposureStack stack = new ExposureStack();
        for (int k = 0; k < 3; k++) {
            PpmImage img = new PpmImage(4, 4);
            for (int y = 0; y < 4; y++) {
                for (int x = 0; x < 4; x++) {
                    short r = (short) ((x * 60 + y * 20) % 256);
                    short g = (short) ((x * 30 + y * 50) % 256);
                    short b = (short) ((x * 15 + y * 40) % 256);
                    img.getPlane(PpmImage.Plane.RED).setPixel(y, x, r);
                    img.getPlane(PpmImage.Plane.GREEN).setPixel(y, x, g);
                    img.getPlane(PpmImage.Plane.BLUE).setPixel(y, x, b);
                }
            }
            stack.appendFrame(img);
        }
        MertensFusion.FusionOutput out = MertensFusion.fuse(stack);
        PpmImage ref = stack.get(0);
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                check(out.fusedImage.getPlane(PpmImage.Plane.RED).getPixel(y, x) == ref.getPlane(PpmImage.Plane.RED)
                        .getPixel(y, x), "identidad R");
                check(out.fusedImage.getPlane(PpmImage.Plane.GREEN).getPixel(y, x) == ref.getPlane(PpmImage.Plane.GREEN)
                        .getPixel(y, x), "identidad G");
                check(out.fusedImage.getPlane(PpmImage.Plane.BLUE).getPixel(y, x) == ref.getPlane(PpmImage.Plane.BLUE)
                        .getPixel(y, x), "identidad B");
            }
        }
    }

    private static void testRegionQueue() {
        RegionQueue.TileStack s = new RegionQueue.TileStack();
        s.push(1);
        s.push(2);
        s.push(3);
        check(s.pop() == 3 && s.pop() == 2 && s.pop() == 1, "LIFO inválido");

        RegionQueue.CircularQueue q = new RegionQueue.CircularQueue(2);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        check(q.dequeue() == 10 && q.dequeue() == 20 && q.dequeue() == 30, "FIFO inválido");

        RegionQueue.TileDeque d = new RegionQueue.TileDeque(2);
        d.pushBack(2);
        d.pushFront(1);
        d.pushBack(3);
        check(d.popFront() == 1 && d.popBack() == 3 && d.popFront() == 2, "Deque inválido");
    }

    private static void testRegionOrder() {
        RegionOrder bst = new RegionOrder();
        check(bst.insert("r2"), "insert r2");
        check(bst.insert("r1"), "insert r1");
        check(bst.insert("r3"), "insert r3");
        check(!bst.insert("r2"), "duplicado r2");
        check(bst.findWindow("r1") && !bst.findWindow("r9"), "findWindow");
        String[] in = bst.inorder();
        check(in.length == 3 && in[0].equals("r1") && in[1].equals("r2") && in[2].equals("r3"), "inorder");
    }

    private static void testBalancedRegions() {
        BalancedRegions avl = new BalancedRegions();
        String[] keys = { "r01", "r02", "r03", "r04", "r05", "r06", "r07", "r00" };
        for (String k : keys) {
            avl.indexWindows(k);
            check(avl.verifyBalance(), "balance AVL tras insertar " + k);
        }
        check(avl.size() == keys.length && avl.contains("r04"), "tamaño o búsqueda AVL");
    }

    private static void check(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError("Fallo: " + msg);
        }
    }
}
