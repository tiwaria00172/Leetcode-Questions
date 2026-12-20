import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // Subtract contribution as subarray minimum
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] >= curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                ans -= (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        stack.clear();

        // Add contribution as subarray maximum
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] <= curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                ans += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        return ans;
    }
}
