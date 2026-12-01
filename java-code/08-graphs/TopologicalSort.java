// Kahn's algorithm (directed acyclic graph)
List<Integer> topoSort(int n) {
    int[] indeg = new int[n];
    for (int u = 0; u < n; u++)
        for (int v : adj[u]) indeg[v]++;
    Queue<Integer> q = new LinkedList<>();
    for (int u = 0; u < n; u++)
        if (indeg[u] == 0) q.offer(u);
    List<Integer> order = new ArrayList<>();
    while (!q.isEmpty()) {
        int u = q.poll();
        order.add(u);
        for (int v : adj[u]) {
            if (--indeg[v] == 0) q.offer(v);
        }
    }
    return order;   // order.size() < n means there is a cycle
}   // O(V + E)
