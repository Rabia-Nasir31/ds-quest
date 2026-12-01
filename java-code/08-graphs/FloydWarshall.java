// All-pairs shortest paths. Use INF = 1_000_000_000 to avoid overflow.
int[][] floydWarshall(int[][] dist) {
    int n = dist.length;
    for (int k = 0; k < n; k++)              // allow k as a middle stop
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (dist[i][k] + dist[k][j] < dist[i][j])
                    dist[i][j] = dist[i][k] + dist[k][j];
    return dist;
}   // O(V³) time, O(V²) space
