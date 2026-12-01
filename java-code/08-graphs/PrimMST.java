int primMST(int start) {
    boolean[] inTree = new boolean[adj.length];
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
    pq.offer(new int[]{start, 0});
    int total = 0;
    while (!pq.isEmpty()) {
        int[] top = pq.poll();             // cheapest edge into the tree
        int u = top[0];
        if (inTree[u]) continue;
        inTree[u] = true;
        total += top[1];
        for (Edge e : adj[u]) {
            if (!inTree[e.to]) pq.offer(new int[]{e.to, e.w});
        }
    }
    return total;
}   // O(E log V)
