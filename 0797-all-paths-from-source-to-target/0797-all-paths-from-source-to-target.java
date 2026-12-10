class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
         List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        dfs(0, graph.length - 1, graph, path, ans);

        return ans;
    }

    void dfs(int node, int target, int[][] graph,
             List<Integer> path, List<List<Integer>> ans) {

        path.add(node);

        if (node == target) {
            ans.add(new ArrayList<>(path));
        } else {
            for (int next : graph[node]) {
                dfs(next, target, graph, path, ans);
            }
        }

        path.remove(path.size() - 1);
    }
}