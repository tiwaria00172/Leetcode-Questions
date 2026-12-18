class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        long totalCost = prefCost[n];
        long lk = k;

        for (int i = 1; i <= n; i++) {
            long base = lk * (totalCost - prefCost[i]);
            for (int j = 0; j < i; j++) {
                long segCost = (prefNums[i] + lk) * (prefCost[i] - prefCost[j]);
                long candidate = dp[j] + segCost + base;
                if (candidate < dp[i]) {
                    dp[i] = candidate;
                }
            }
        }

        return dp[n];
    }
}
