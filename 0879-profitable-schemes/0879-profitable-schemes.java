class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
         int mod = 1000000007;

        int[][] dp = new int[n + 1][minProfit + 1];

        dp[0][0] = 1;

        for (int i = 0; i < group.length; i++) {

            int people = group[i];
            int earn = profit[i];

            for (int j = n; j >= people; j--) {

                for (int k = minProfit; k >= 0; k--) {

                    int newProfit = Math.min(minProfit, k + earn);

                    dp[j][newProfit] = (dp[j][newProfit]
                            + dp[j - people][k]) % mod;
                }
            }
        }

        int ans = 0;

        for (int i = 0; i <= n; i++) {
            ans = (ans + dp[i][minProfit]) % mod;
        }

        return ans;
    }
}