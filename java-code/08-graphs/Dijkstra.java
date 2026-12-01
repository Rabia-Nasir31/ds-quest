class Edge { int to, w; Edge(int to, int w) { this.to = to; this.w = w; } }
LinkedList<Edge>[] adj;

int[] dijkstra(int src) {
    int[] dist = new int[adj.length];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
    pq.offer(new int[]{src, 0});
    while (!pq.isEmpty()) {
        int[] top = pq.poll();             // closest unfinished node
        int u = top[0];
        if (top[1] > dist[u]) continue;    // stale entry, skip
        for (Edge e : adj[u]) {
            int nd = dist[u] + e.w;
            if (nd < dist[e.to]) {          // relax the edge
                dist[e.to] = nd;
                pq.offer(new int[]{e.to, nd});
            }
        }
    }
    return dist;
}   // O((V + E) log V). Needs non-negative weights.
