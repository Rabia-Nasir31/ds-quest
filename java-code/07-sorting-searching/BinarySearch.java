static int binarySearch(int[] a, int target) {
    int lo = 0, hi = a.length - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;              // avoids int overflow
        if (a[mid] == target) return mid;
        if (a[mid] < target) lo = mid + 1;         // throw away left half
        else hi = mid - 1;                         // throw away right half
    }
    return -1;
}   // O(log n): 1,000,000 items need at most 20 checks
