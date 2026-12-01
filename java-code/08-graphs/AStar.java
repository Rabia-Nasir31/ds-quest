// A* = Dijkstra + a heuristic that pulls the search toward the goal.
// With h() returning 0 this is exactly Dijkstra's algorithm.
int aStar(int[][] cost, int sr, int sc, int tr, int tc) {  // cost -1 = wall
    int R = cost.length, C = cost[0].length;
    int[][] g = new int[R][C];
    for (int[] row : g) Arrays.fill(row, Integer.MAX_VALUE);
    PriorityQueue<int[]> open = new PriorityQueue<>((a, b) -> a[2] - b[2]); // {r, c, f}
    g[sr][sc] = 0;
    open.offer(new int[]{sr, sc, h(sr, sc, tr, tc)});
    int[][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    while (!open.isEmpty()) {
        int[] cur = open.poll();
        int r = cur[0], c = cur[1];
        if (r == tr && c == tc) return g[r][c];
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr < 0 || nc < 0 || nr >= R || nc >= C || cost[nr][nc] < 0) continue;
            int ng = g[r][c] + cost[nr][nc];
            if (ng < g[nr][nc]) {
                g[nr][nc] = ng;
                open.offer(new int[]{nr, nc, ng + h(nr, nc, tr, tc)});
            }
        }
    }
    return -1;
}
int h(int r, int c, int tr, int tc) {             // Manhattan distance
    return Math.abs(r - tr) + Math.abs(c - tc);
}
