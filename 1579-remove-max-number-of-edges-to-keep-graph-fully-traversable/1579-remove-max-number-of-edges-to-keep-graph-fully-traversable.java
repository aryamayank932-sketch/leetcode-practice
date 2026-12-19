
class Solution {

    int[] parent;
    int[] rank;

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    boolean union(int a, int b) {

        int x = find(a);
        int y = find(b);

        if (x == y)
            return false;

        if (rank[x] < rank[y]) {
            parent[x] = y;
        }
        else if (rank[x] > rank[y]) {
            parent[y] = x;
        }
        else {
            parent[y] = x;
            rank[x]++;
        }

        return true;
    }

    public int maxNumEdgesToRemove(int n, int[][] edges) {

        parent = new int[n + 1];
        rank = new int[n + 1];

        for (int i = 1; i <= n; i++)
            parent[i] = i;

        int count = 0;
        int used = 0;

        // Type 3: Alice and Bob
        for (int[] e : edges) {
            if (e[0] == 3) {
                if (union(e[1], e[2]))
                    used++;
                else
                    count++;
            }
        }

        int[] saveParent = parent.clone();
        int[] saveRank = rank.clone();

        // Type 1: Alice
        for (int[] e : edges) {
            if (e[0] == 1) {
                if (union(e[1], e[2]))
                    used++;
                else
                    count++;
            }
        }

        int alice = 0;

        for (int i = 1; i <= n; i++) {
            if (find(i) == i)
                alice++;
        }

        // Restore DSU for Bob
        parent = saveParent.clone();
        rank = saveRank.clone();

        // Type 2: Bob
        for (int[] e : edges) {
            if (e[0] == 2) {
                if (union(e[1], e[2]))
                    used++;
                else
                    count++;
            }
        }

        int bob = 0;

        for (int i = 1; i <= n; i++) {
            if (find(i) == i)
                bob++;
        }

        if (alice != 1 || bob != 1)
            return -1;

        return count;
    }
}
