
class Solution {
    public int maxProfit(int[] prices) {

        // memo[i][0] = Maximum profit on day i without holding stock
        // memo[i][1] = Maximum profit on day i while holding stock
        Integer[][] memo = new Integer[prices.length][2];

        return dfs(prices, 0, false, memo);
    }

    private int dfs(int[] prices, int i, boolean holding, Integer[][] memo) {

        // Reached the end of the array
        if (i == prices.length) {
            return 0;
        }

        // Convert holding status into an array index
        int state = holding ? 1 : 0;

        // Return cached result if already calculated
        if (memo[i][state] != null) {
            return memo[i][state];
        }

        // Option 1: Skip today
        int skip = dfs(prices, i + 1, holding, memo);

        int take;

        if (holding) {

            // Option 2: Sell today's stock
            take = prices[i] + dfs(prices, i + 1, false, memo);

        } else {

            // Option 2: Buy today's stock
            take = -prices[i] + dfs(prices, i + 1, true, memo);
        }

        // Store the maximum profit for this state
        memo[i][state] = Math.max(skip, take);

        return memo[i][state];
    }
}

// Dynamic Programming Top Down 
// Time Complexity: O(n)
// Space Complexity: O(n)
