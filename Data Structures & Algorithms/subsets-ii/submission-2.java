class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> subset = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        backtrack(nums, 0, subset, res);

        return res;  
    }

    private void backtrack(int[] nums, int i, List<Integer> subset, List<List<Integer>> res){
        if (i == nums.length){
            res.add(new ArrayList<>(subset));
            return ; 
        }

        subset.add(nums[i]);

        backtrack(nums, i + 1, subset, res);

        subset.remove(subset.size() - 1);

        while (i + 1 < nums.length && nums[i] == nums[i + 1]){
            i++;
        }

        backtrack(nums, i + 1, subset, res);

    }
}
