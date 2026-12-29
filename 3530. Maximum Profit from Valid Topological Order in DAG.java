import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // prereq[v] stores a bitmask of all nodes u that must come before v (u -> v)
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int totalStates = 1 << n;
        int[] dp = new int[totalStates];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalStates; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            // 1-based index of the next position in the topological order
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                // Check if node i is not yet visited and all its prerequisites are visited
                if ((mask & (1 << i)) == 0 && (mask & prereq[i]) == prereq[i]) {
                    int nextMask = mask | (1 << i);
                    int nextProfit = dp[mask] + score[i] * pos;
                    if (nextProfit > dp[nextMask]) {
                        dp[nextMask] = nextProfit;
                    }
                }
            }
        }

        return dp[totalStates - 1];
    }
}
