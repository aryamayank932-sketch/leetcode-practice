class Solution {
    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        ArrayList<Integer>[] red = new ArrayList[n];
        ArrayList<Integer>[] blue = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            red[i] = new ArrayList<>();
            blue[i] = new ArrayList<>();
        }

        for (int[] e : redEdges)
            red[e[0]].add(e[1]);

        for (int[] e : blueEdges)
            blue[e[0]].add(e[1]);

        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        boolean[][] vis = new boolean[n][2];

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{0, 0, 0});
        q.add(new int[]{0, 1, 0});

        vis[0][0] = true;
        vis[0][1] = true;

        while (!q.isEmpty()) {

            int[] cur = q.poll();

            int node = cur[0];
            int color = cur[1];
            int dist = cur[2];

            if (ans[node] == -1 || dist < ans[node])
                ans[node] = dist;

            if (color == 0) {
                for (int next : blue[node]) {
                    if (!vis[next][1]) {
                        vis[next][1] = true;
                        q.add(new int[]{next, 1, dist + 1});
                    }
                }
            } 
            else {
                for (int next : red[node]) {
                    if (!vis[next][0]) {
                        vis[next][0] = true;
                        q.add(new int[]{next, 0, dist + 1});
                    }
                }
            }
        }

        return ans;
    }
}