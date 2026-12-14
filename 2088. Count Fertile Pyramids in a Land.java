class Solution {
    public int countPyramids(int[][] grid) {
        return countUpright(grid) + countUpright(reverseRows(grid));
    }

    private int countUpright(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (i + 1 < m && j - 1 >= 0 && j + 1 < n) {
                        int minSub = Math.min(
                            dp[i + 1][j - 1],
                            Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                        );
                        dp[i][j] = 1 + minSub;
                    } else {
                        dp[i][j] = 1;
                    }
                    total += dp[i][j] - 1;
                }
            }
        }
        return total;
    }

    private int[][] reverseRows(int[][] grid) {
        int m = grid.length;
        int[][] reversed = new int[m][];
        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i].clone();
        }
        return reversed;
    }
}
