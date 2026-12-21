class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        memo = new Boolean[n1 + 1][n2 + 1][2000];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (diff > 0) {
            if (j < n2 && dfs(s1, s2, i, j + 1, diff - 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else if (diff < 0) {
            if (i < n1 && dfs(s1, s2, i + 1, j, diff + 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                if (dfs(s1, s2, i + 1, j + 1, 0)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        return memo[i][j][diff + 1000] = false;
    }
}
