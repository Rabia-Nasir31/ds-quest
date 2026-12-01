LinkedList<Integer>[] adj;

void dfs(int u, boolean[] seen) {
    seen[u] = true;
    System.out.print(u + " ");            // visit u
    for (int next : adj[u]) {
        if (!seen[next]) {
            dfs(next, seen);              // go deep first
        }
    }
    // returning here = backtracking
}   // O(V + E)
