class Solution {
    public boolean search(int[] nums, int target) {
        for (int num : nums){
            if (num == target){
                return true;
            }
        }
        return false; 
    }
}

// Brute Force 
// Time Complexity: O(n)
// Space Complexity: O(1)