int[] parent;                                   // Union-Find (disjoint set)
int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }

int kruskalMST(int n, List<int[]> edges) {      // edge = {u, v, w}
    edges.sort((a, b) -> a[2] - b[2]);          // cheapest first
    parent = new int[n];
    for (int i = 0; i < n; i++) parent[i] = i;
    int total = 0;
    for (int[] e : edges) {
        int ru = find(e[0]), rv = find(e[1]);
        if (ru != rv) {                         // different trees: no cycle
            parent[ru] = rv;                    // union
            total += e[2];
        }                                       // same tree: skip (cycle)
    }
    return total;
}   // O(E log E)
