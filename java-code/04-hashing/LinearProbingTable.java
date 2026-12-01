public class LinearProbingTable {
    private static final String DELETED = "<deleted>";   // tombstone
    private final String[] t = new String[11];             // m = 11 (prime)

    private int h(String key) {                            // ASCII-sum hash
        int sum = 0;
        for (char c : key.toCharArray()) sum += c;
        return sum % t.length;
    }

    public int insert(String key) {
        for (int i = 0; i < t.length; i++) {
            int j = (h(key) + i) % t.length;              // linear probe
            if (t[j] == null || t[j] == DELETED) { t[j] = key; return j; }
        }
        return -1;                                         // table full
    }

    public int search(String key) {
        for (int i = 0; i < t.length; i++) {
            int j = (h(key) + i) % t.length;
            if (t[j] == null) return -1;                   // empty: stop
            if (key.equals(t[j])) return j;                // DELETED: keep going
        }
        return -1;
    }

    public void delete(String key) {
        int j = search(key);
        if (j >= 0) t[j] = DELETED;    // NOT null, or later searches would stop early
    }
}
// Quadratic: j = (h + i * i) % m
// Double:    j = (h1 + i * h2) % m, where h2 = 7 - (sum % 7) is never 0
