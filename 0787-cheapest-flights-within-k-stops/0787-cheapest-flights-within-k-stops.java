
class Solution {
    public int findCheapestPrice(int n, int[][] flights,
        int src, int dst, int k) {

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] f : flights) {
            adj.get(f[0]).add(new int[]{f[1], f[2]});
        }

        int[][] dist = new int[n][k + 2];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[1] - b[1]
        );

        pq.add(new int[]{src, 0, 0});
        dist[src][0] = 0;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int node = curr[0];
            int cost = curr[1];
            int stops = curr[2];

            if (node == dst) {
                return cost;
            }

            if (stops == k + 1) {
                continue;
            }

            for (int[] edge : adj.get(node)) {

                int next = edge[0];
                int price = edge[1];

                int newCost = cost + price;
                int newStops = stops + 1;

                if (newCost < dist[next][newStops]) {

                    dist[next][newStops] = newCost;

                    pq.add(new int[]{
                        next, newCost, newStops
                    });
                }
            }
        }

        return -1;
    }
}
