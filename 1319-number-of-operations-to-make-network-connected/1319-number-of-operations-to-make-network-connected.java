class Solution {
    public int makeConnected(int n, int[][] connections) {
        if (connections.length < n - 1) {
            return -1;
        }

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : connections) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        boolean[] vis = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                dfs(i, graph, vis);
                count++;
            }
        }

        return count - 1;
    }

    void dfs(int node, List<List<Integer>> graph, boolean[] vis) {
        vis[node] = true;

        for (int next : graph.get(node)) {
            if (!vis[next]) {
                dfs(next, graph, vis);
            }
        }
    }
}