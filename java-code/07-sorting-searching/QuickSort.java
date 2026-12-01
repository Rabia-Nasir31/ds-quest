static void quickSort(int[] a, int lo, int hi) {
    if (lo >= hi) return;
    int pivot = a[hi], i = lo;                     // Lomuto partition
    for (int j = lo; j < hi; j++) {
        if (a[j] < pivot) {
            int t = a[i]; a[i] = a[j]; a[j] = t;
            i++;
        }
    }
    int t = a[i]; a[i] = a[hi]; a[hi] = t;         // pivot lands in final spot
    quickSort(a, lo, i - 1);
    quickSort(a, i + 1, hi);
}   // sorted input + last-element pivot = O(n²) worst case
