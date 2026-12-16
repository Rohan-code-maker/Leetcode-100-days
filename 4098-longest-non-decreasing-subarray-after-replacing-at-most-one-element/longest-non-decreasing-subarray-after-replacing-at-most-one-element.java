
class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Initialize both arrays
        for (int i = 0; i < n; i++) {
            left[i] = 1;
            right[i] = 1;
        }

        // Calculate non-decreasing subarray ending at i
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Calculate non-decreasing subarray starting at i
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        // Find maximum without replacement
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        // Try replacing every possible position
        for (int i = 0; i < n; i++) {

            int l = (i > 0) ? left[i - 1] : 0;
            int r = (i < n - 1) ? right[i + 1] : 0;

            // Can connect left and right parts
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans, l + 1 + r);

            } else {
                ans = Math.max(ans, Math.max(l + 1, r + 1));
            }
        }

        return ans;
    }
}
