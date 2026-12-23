class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            // Remove element outside the allowed window
            if (i > k) {
                set.remove(nums[i - k - 1]);
            }

            // Duplicate found within distance k
            if (!set.add(nums[i])) {
                return true;
            }
        }

        return false;
    }
}

// Optimised: HashSet + Sliding Window
// Time Complexity: O(n)
// Space Complexity: O(min(n, k))