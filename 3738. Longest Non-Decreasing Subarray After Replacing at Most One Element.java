class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of non-decreasing subarray ending at i
        // right[i]: length of non-decreasing subarray starting at i
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        right[n - 1] = 1;

        int maxLeft = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i - 1] <= nums[i]) ? left[i - 1] + 1 : 1;
            if (left[i] > maxLeft) {
                maxLeft = left[i];
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        // Extending the best run by 1 (if possible) handles "at most one" replacement at an edge
        int ans = Math.min(n, maxLeft + 1);

        // Try replacing nums[i] to stitch left[i - 1] and right[i + 1]
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return ans;
    }
}
