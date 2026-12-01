// Graph = array of linked lists (adjacency list)
LinkedList<Integer>[] adj;

void bfs(int start) {
    boolean[] seen = new boolean[adj.length];
    Queue<Integer> q = new LinkedList<>();
    seen[start] = true;
    q.offer(start);
    while (!q.isEmpty()) {
        int u = q.poll();                 // visit u
        System.out.print(u + " ");
        for (int next : adj[u]) {
            if (!seen[next]) {
                seen[next] = true;
                q.offer(next);
            }
        }
    }
}   // O(V + E): level by level
