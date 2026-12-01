public class MyHashMap {
    // Each bucket holds a linked list of entries (separate chaining)
    private static class Entry {
        String key;
        int value;
        Entry next;
        Entry(String key, int value) { this.key = key; this.value = value; }
    }

    private Entry[] buckets = new Entry[4];
    private int size;

    private int indexFor(String key) {
        int h = key.hashCode();
        h = h ^ (h >>> 16);                 // mix high bits (like java.util.HashMap)
        return h & (buckets.length - 1);    // same as h % length when length is a power of 2
    }

    public void put(String key, int value) {        // O(1) average
        int i = indexFor(key);
        Entry cur = buckets[i];
        while (cur != null) {
            if (cur.key.equals(key)) { cur.value = value; return; }
            if (cur.next == null) break;
            cur = cur.next;
        }
        Entry e = new Entry(key, value);
        if (cur == null) buckets[i] = e;
        else cur.next = e;
        size++;
        if (size > buckets.length * 0.75) resize();  // load factor
    }

    public Integer get(String key) {                // O(1) average, O(n) worst
        Entry cur = buckets[indexFor(key)];
        while (cur != null) {
            if (cur.key.equals(key)) return cur.value;
            cur = cur.next;
        }
        return null;
    }

    public boolean remove(String key) {
        int i = indexFor(key);
        Entry cur = buckets[i], prev = null;
        while (cur != null && !cur.key.equals(key)) {
            prev = cur;
            cur = cur.next;
        }
        if (cur == null) return false;
        if (prev == null) buckets[i] = cur.next;
        else prev.next = cur.next;
        size--;
        return true;
    }

    private void resize() {                          // O(n), but rare
        Entry[] old = buckets;
        buckets = new Entry[old.length * 2];
        size = 0;
        for (Entry head : old)
            for (Entry e = head; e != null; e = e.next)
                put(e.key, e.value);
    }
}
