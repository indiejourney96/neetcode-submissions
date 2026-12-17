class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for (int i = 0; i < n ; i++){
            nums1[i + m] = nums2[i]; // add nums2 elements to back of nums1
        }
        Arrays.sort(nums1);
    }
}

// Sorting 
// Copying nums2: O(n)
// Sorting nums1: O((m+n) log(m+n))
// Overall time: O((m+n) log(m+n))
// Space: Depends on the sorting implementation.