class Solution {
    public int[] sortArray(int[] nums) {
        if (nums.length <= 1){
            return nums; 
        }
        int[] temp = new int[nums.length];

        int left = 0; 
        int right = nums.length - 1; 

        mergeSort(nums, temp, left, right);
        
        return nums; 
    }

    private static void mergeSort(int[] nums, int[] temp, int left, int right){
        if (left >= right){
            return;
        }
        
        int mid = left + (right - left) / 2;

        mergeSort(nums, temp, left, mid);
        mergeSort(nums, temp, mid + 1, right);
        merge(nums, temp, left, mid, right);

    }


    private static void merge(int[] nums, int[] temp, int left, int mid, int right){
        int i = left; 
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right){
            if (nums[i] <= nums[j]){
                temp[k] = nums[i];
                k++; i++;
            } else {
                temp[k] = nums[j];
                k++; j++;
            }
        }

        while (i <= mid){
            temp[k] = nums[i];
            k++; i++;
        } 

        while (j <= right){
            temp[k] = nums[j];
            k++; j++;
        }

        for (int idx = left; idx <= right; idx++){
            nums[idx] = temp[idx];
        }


    }
}

// Merge Sort
// Time Complexity: O(n2)
// Space Complexity: O(1)