class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> subset = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();

        backtrack(n, k, 1, subset, res);

        return res;
    }

    private void backtrack(int n, int k, int i,
                           List<Integer> subset,
                           List<List<Integer>> res) {

        // Found a valid combination
        if (subset.size() == k) {
            res.add(new ArrayList<>(subset));
            return;
        }

        // No more numbers to consider
        if (i > n) {
            return;
        }

        // Choose current number
        subset.add(i);
        backtrack(n, k, i + 1, subset, res);

        // Backtrack
        subset.remove(subset.size() - 1);

        // Skip current number
        backtrack(n, k, i + 1, subset, res);
    }
}

// Backtracking 
// Time/Space Complexity: refer to solution:backtracking 1
