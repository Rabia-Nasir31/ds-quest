// DFS: goes as deep as possible, then backtracks
boolean dfs(char[][] grid, int r, int c, boolean[][] seen) {
    if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return false;
    if (grid[r][c] == '#' || seen[r][c]) return false;
    seen[r][c] = true;
    if (grid[r][c] == 'T') return true;           // reached the target
    return dfs(grid, r - 1, c, seen) || dfs(grid, r, c + 1, seen)
        || dfs(grid, r + 1, c, seen) || dfs(grid, r, c - 1, seen);
}   // finds A path, usually NOT the shortest
