public class MinHeap {
    private int[] a = new int[16];
    private int size;

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i)   { return 2 * i + 1; }
    private int right(int i)  { return 2 * i + 2; }

    public void insert(int x) {                    // O(log n)
        if (size == a.length) a = java.util.Arrays.copyOf(a, size * 2);
        a[size] = x;
        int i = size++;
        while (i > 0 && a[i] < a[parent(i)]) {     // sift up
            swap(i, parent(i));
            i = parent(i);
        }
    }

    public int peek() { return a[0]; }             // O(1)

    public int extractMin() {                      // O(log n)
        int top = a[0];
        a[0] = a[--size];
        siftDown(0);
        return top;
    }

    private void siftDown(int i) {
        while (true) {
            int l = left(i), r = right(i), best = i;
            if (l < size && a[l] < a[best]) best = l;
            if (r < size && a[r] < a[best]) best = r;
            if (best == i) return;
            swap(i, best);
            i = best;
        }
    }

    public static MinHeap buildHeap(int[] data) {  // O(n), not O(n log n)!
        MinHeap h = new MinHeap();
        h.a = data.clone(); h.size = data.length;
        for (int i = h.size / 2 - 1; i >= 0; i--) h.siftDown(i);
        return h;
    }

    private void swap(int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
}
