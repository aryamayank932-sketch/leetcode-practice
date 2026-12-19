class Solution {
    public int shortestPath(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][][] vis = new boolean[m][n][k + 1];

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{0, 0, k});

        vis[0][0][k] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        int steps = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            while (size-- > 0) {

                int[] cur = q.poll();

                int x = cur[0];
                int y = cur[1];
                int obs = cur[2];

                if (x == m - 1 && y == n - 1)
                    return steps;

                for (int i = 0; i < 4; i++) {

                    int nx = x + dx[i];
                    int ny = y + dy[i];

                    if (nx >= 0 && ny >= 0 && nx < m && ny < n) {

                        int nk = obs - grid[nx][ny];

                        if (nk >= 0 && !vis[nx][ny][nk]) {

                            vis[nx][ny][nk] = true;

                            q.add(new int[]{nx, ny, nk});
                        }
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}