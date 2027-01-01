class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
         int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i < strs.length; i++) {

            int zero = 0;
            int one = 0;

            for (int j = 0; j < strs[i].length(); j++) {

                if (strs[i].charAt(j) == '0') {
                    zero++;
                } else {
                    one++;
                }
            }

            for (int a = m; a >= zero; a--) {

                for (int b = n; b >= one; b--) {

                    dp[a][b] = Math.max(dp[a][b],
                            dp[a - zero][b - one] + 1);
                }
            }
        }

        return dp[m][n];
    }
}