class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for (int i = 0; i < n; i++){
            nums1[i + m] = nums2[i]; // add nums2 elements to back of nums1
        }
        Arrays.sort(nums1);
    }
}

// Sorting
// Time Complexity: O((m+n) log(m+n))
// Space Complexity: O(1 or n) depending on sorting algo