import java.util.*;

class BloomFilter {
    private final BitSet bits;
    private final int m, k;
    BloomFilter(int m, int k) { this.m = m; this.k = k; bits = new BitSet(m); }

    private int hash(String s, int i) {                 // i-th hash function
        int h1 = s.hashCode(), h2 = (h1 >>> 16) | 1;
        return Math.floorMod(h1 + i * h2, m);           // double hashing trick
    }
    public void add(String s) { for (int i = 0; i < k; i++) bits.set(hash(s, i)); }

    public boolean mightContain(String s) {
        for (int i = 0; i < k; i++) if (!bits.get(hash(s, i))) return false; // definitely not
        return true;                                                          // probably yes
    }
}
