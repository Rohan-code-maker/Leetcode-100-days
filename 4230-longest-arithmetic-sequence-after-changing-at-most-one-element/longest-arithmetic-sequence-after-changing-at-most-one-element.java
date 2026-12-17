
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] diff = new int[n];

        // Calculate differences between adjacent elements
        for (int i = 1; i < n; i++) {
            diff[i] = nums[i] - nums[i - 1];
        }

        // left[i]: Longest arithmetic subarray ending at i
        // right[i]: Longest arithmetic subarray starting at i
        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 2;
            right[i] = 2;
        }

        left[0] = 1;
        right[n - 1] = 1;

        // Build left lengths
        for (int i = 2; i < n; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Build right lengths
        for (int i = n - 3; i >= 0; i--) {
            if (diff[i + 1] == diff[i + 2]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int answer = 3;

        // Try replacing each index
        for (int i = 0; i < n; i++) {

            // No replacement needed
            answer = Math.max(answer, left[i]);
            answer = Math.max(answer, right[i]);

            // Replace current element to extend left side
            if (i > 0) {
                answer = Math.max(answer, left[i - 1] + 1);
            }

            // Replace current element to extend right side
            if (i + 1 < n) {
                answer = Math.max(answer, right[i + 1] + 1);
            }

            // Try connecting both sides
            if (i > 0 && i < n - 1) {

                int d = nums[i + 1] - nums[i - 1];

                // Middle element must be an integer
                if (d % 2 == 0) {

                    d /= 2;

                    int length = 3;

                    // Extend the left side
                    if (i > 1 && d == diff[i - 1]) {
                        length += left[i - 1] - 1;
                    }

                    // Extend the right side
                    if (i < n - 2 && d == diff[i + 2]) {
                        length += right[i + 1] - 1;
                    }

                    answer = Math.max(answer, length);
                }
            }
        }

        return answer;
    }
}
