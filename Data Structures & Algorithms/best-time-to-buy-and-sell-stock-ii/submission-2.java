

class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;

        // Two states:
        // dp[i][0] = Maximum profit when not holding stock
        // dp[i][1] = Maximum profit when holding stock
        int[][] dp = new int[n + 1][2];

        // Base case:
        // After the last day, no more transactions can be made.
        dp[n][0] = 0;
        dp[n][1] = 0;

        // Calculate from the last day backwards
        for (int i = n - 1; i >= 0; i--) {

            // Not holding: Skip or Buy
            dp[i][0] = Math.max(
                dp[i + 1][0],
                -prices[i] + dp[i + 1][1]
            );

            // Holding: Skip or Sell
            dp[i][1] = Math.max(
                dp[i + 1][1],
                prices[i] + dp[i + 1][0]
            );
        }

        // Initially, we are not holding any stock
        return dp[0][0];
    }
}


// Dynamic Programming Bottom Up 
// Time Complexity: O(n)
// Space Complexity: O(n)
