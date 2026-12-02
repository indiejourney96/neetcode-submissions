
class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int n = nums.length;

        // Build prefix sum array
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int minLength = Integer.MAX_VALUE;

        // Try every starting position
        for (int i = 0; i < n; i++) {

            int required = prefix[i] + target;

            // Binary search for the smallest valid ending position
            int left = i + 1;
            int right = n;
            int index = -1;

            while (left <= right) {

                int mid = left + (right - left) / 2;

                if (prefix[mid] >= required) {
                    index = mid;
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }

            // Update minimum length if a valid subarray exists
            if (index != -1) {
                minLength = Math.min(minLength, index - i);
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}

// Prefix sum + binary search
// Time: O(n log n)
// Space: O(1)
