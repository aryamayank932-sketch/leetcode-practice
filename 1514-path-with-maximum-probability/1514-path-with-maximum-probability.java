
class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb,int start, int end) {

        List<List<double[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];
            double p = succProb[i];

            adj.get(u).add(new double[]{v, p});
            adj.get(v).add(new double[]{u, p});
        }

        double[] prob = new double[n];
        prob[start] = 1.0;

        PriorityQueue<double[]> pq =
            new PriorityQueue<>((a, b) ->
                Double.compare(b[1], a[1]));

        pq.add(new double[]{start, 1.0});

        while (!pq.isEmpty()) {

            double[] curr = pq.poll();

            int node = (int) curr[0];
            double probability = curr[1];

            if (node == end) {
                return probability;
            }

            if (probability < prob[node]) {
                continue;
            }

            for (double[] edge : adj.get(node)) {

                int next = (int) edge[0];
                double p = edge[1];

                double newProb = probability * p;

                if (newProb > prob[next]) {

                    prob[next] = newProb;

                    pq.add(new double[]{
                        next, newProb
                    });
                }
            }
        }

        return 0.0;
    }
}
