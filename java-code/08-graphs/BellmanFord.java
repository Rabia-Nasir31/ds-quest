int[] bellmanFord(int n, List<int[]> edges, int src) {   // edge = {u, v, w}
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;
    for (int round = 1; round < n; round++) {           // V - 1 rounds
        boolean changed = false;
        for (int[] e : edges) {
            if (dist[e[0]] != Integer.MAX_VALUE && dist[e[0]] + e[2] < dist[e[1]]) {
                dist[e[1]] = dist[e[0]] + e[2];
                changed = true;
            }
        }
        if (!changed) break;                            // early exit
    }
    // One more pass that still improves something = negative cycle
    return dist;
}   // O(V * E). Works with negative weights.
