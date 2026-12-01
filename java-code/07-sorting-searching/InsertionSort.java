static void insertionSort(int[] a) {
    for (int i = 1; i < a.length; i++) {
        int key = a[i];
        int j = i - 1;
        while (j >= 0 && a[j] > key) {            // shift bigger items right
            a[j + 1] = a[j];
            j--;
        }
        a[j + 1] = key;                            // drop key into the gap
    }
}   // great for small or nearly sorted arrays
