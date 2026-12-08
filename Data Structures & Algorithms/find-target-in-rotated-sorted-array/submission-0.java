class Solution {
    public int search(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++){
            if (nums[i] == target){
                return i; 
            }
        }

        return -1; 
    }
}

// Brute Force 
// Time Complexity: O(n)
// Space Complexity: O(1)
