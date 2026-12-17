class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        // Extend an existing arithmetic subarray by 1 if possible
        ans = Math.min(n, ans + 1);

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            if (i > 0 && i + 1 < n) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long step = diff / 2;

                    int leftLen = 1;
                    if (i - 1 == 0 || (long) nums[i - 1] - nums[i - 2] == step) {
                        leftLen = left[i - 1];
                    }

                    int rightLen = 1;
                    if (i + 1 == n - 1 || (long) nums[i + 2] - nums[i + 1] == step) {
                        rightLen = right[i + 1];
                    }

                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }

        return ans;
    }
}
