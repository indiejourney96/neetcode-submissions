public class Solution {
    public int majorityElement(int[] nums) {

        // res = current candidate for majority element
        // count = how much "lead" the candidate currently has
        int res = 0, count = 0;

        for (int num : nums) {

            // Current candidate has been fully cancelled out —
            // drop it and start fresh with the current number
            if (count == 0) {
                res = num;
            }

            // If num matches our candidate, it strengthens the lead (+1)
            // If num is different, it cancels one vote out (-1)
            if (num == res) {
                count++;
            } else {
                count--;
            }
        }

        // The majority element always survives the cancellations
        // because it appears more than n/2 times
        return res;
    }
}

// -------------------------------------------------------
// ALGORITHM: Boyer-Moore Voting Algorithm
// INTUITION: Pair up and cancel different values against
//            each other. The majority element always
//            has votes left at the end.
//
// Time:  O(n) — single pass through the array
// Space: O(1) — only two variables used, no extra storage
// -------------------------------------------------------