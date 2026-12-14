class Solution {
    public int searchInsert(int[] nums, int target) {
        int l = 0; 
        int r = nums.length - 1; 

        while (l <= r){
            int mid = l + (r - l)/2 ; 

            if (nums[mid] == target){
                return mid;
            }
            if (nums[mid] > target){
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return l; 
        // left pointer naturally lands on the correct insertion position
    }
}

// Binary Search 
// Time Complexity: O(log n)
// Space Complexity: O(1)