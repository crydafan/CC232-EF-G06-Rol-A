package dev.crydafan.fusion;

public class RegionQueue {

    public static final class TileStack {
        private static final class Node {
            final int value;
            Node next;

            Node(int value, Node next) {
                this.value = value;
                this.next = next;
            }
        }

        private Node top;
        private int size;

        public void push(int value) {
            top = new Node(value, top);
            size++;
        }

        public int pop() {
            if (top == null) {
                throw new IllegalStateException("Pila vacía");
            }
            int v = top.value;
            top = top.next;
            size--;
            return v;
        }

        public int peek() {
            if (top == null) {
                throw new IllegalStateException("Pila vacía");
            }
            return top.value;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public int size() {
            return size;
        }
    }
}
