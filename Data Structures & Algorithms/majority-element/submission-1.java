class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums); 
        // If we sort the array, the majority element occupy the middle position.

        return nums[nums.length / 2];
    }
}

// Sorting  
// Time Complexity: O(n log n)
// Space Complexity: O(1) or O(n) depending on sorting algo