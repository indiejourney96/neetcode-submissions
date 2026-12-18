class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;          // Last valid element of nums1 
        int j = n - 1;          // Last element of nums2
        int k = m + n - 1;      // Last position in nums1

        while (j >= 0){ // add nums2 into nums1
            if (i >= 0 && nums1[i] > nums2[j]){
                nums1[k] = nums1[i]; // add last element of num1 to last position of num1
                i--;
            } else {
                nums1[k] = nums2[j]; // add last element of num2 to last position of num1
                j--;
            }

            k--;
        }
    }
}

// 3 Pointers
// Time Complexity: O(m + n)
// Space Complexity: O(1)