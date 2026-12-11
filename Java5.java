class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        final int INF = m + 1;

        // dp[i][k] = minimal index in t (next free position) after matching
        // the first i chars of s using k replacements (k = 0 or 1)
        int[][] dp = new int[n + 1][2];
        for (int[] row : dp) java.util.Arrays.fill(row, INF);
        dp[0][0] = 0;

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < 2; k++) {
                int p = dp[i][k];
                if (p > m) continue;

                // Option 1: match s[i] exactly with the next occurrence in t
                for (int j = p; j < m; j++) {
                    if (t.charAt(j) == s.charAt(i)) {
                        dp[i + 1][k] = Math.min(dp[i + 1][k], j + 1);
                        break;
                    }
                }

                // Option 2: replace s[i] with t[p] (uses the one replacement)
                if (k == 0 && p < m) {
                    dp[i + 1][1] = Math.min(dp[i + 1][1], p + 1);
                }
            }
        }

        return dp[n][0] <= m || dp[n][1] <= m;
    }
}
