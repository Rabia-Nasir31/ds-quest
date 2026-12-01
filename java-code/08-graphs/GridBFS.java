// BFS: shortest path in an UNWEIGHTED grid ('#' = wall)
int bfs(char[][] grid, int sr, int sc, int tr, int tc) {
    int R = grid.length, C = grid[0].length;
    int[][] dist = new int[R][C];
    for (int[] row : dist) Arrays.fill(row, -1);
    Queue<int[]> q = new LinkedList<>();          // FIFO queue
    q.offer(new int[]{sr, sc});
    dist[sr][sc] = 0;
    int[][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    while (!q.isEmpty()) {
        int[] cur = q.poll();
        if (cur[0] == tr && cur[1] == tc) return dist[tr][tc];
        for (int[] d : dirs) {
            int r = cur[0] + d[0], c = cur[1] + d[1];
            if (r < 0 || c < 0 || r >= R || c >= C) continue;
            if (grid[r][c] == '#' || dist[r][c] != -1) continue;
            dist[r][c] = dist[cur[0]][cur[1]] + 1;
            q.offer(new int[]{r, c});
        }
    }
    return -1;                                    // unreachable
}   // O(R * C)
