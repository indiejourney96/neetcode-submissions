class Solution {
    public int maxProfit(int[] prices) {
        int aheadNotHolding = 0;
        int aheadHolding = 0;

        for (int i = prices.length - 1; i >= 0; i--) {
            int currentNotHolding = Math.max(
                aheadNotHolding,
                -prices[i] + aheadHolding
            );

            int currentHolding = Math.max(
                aheadHolding,
                prices[i] + aheadNotHolding
            );

            aheadNotHolding = currentNotHolding;
            aheadHolding = currentHolding;
        }

        return aheadNotHolding;
    }
}


// Dynamic Programming Space Optimised
// Time Complexity: O(n)
// Space Complexity: O(1)
