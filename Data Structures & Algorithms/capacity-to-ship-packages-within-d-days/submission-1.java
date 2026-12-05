class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int maxWeight = 0; 
        int totalWeight = 0; 

        // Find min and max possible capacity 
        for (int w : weights){
            maxWeight = Math.max(maxWeight, w);
            totalWeight += w;
        }

        int left = maxWeight;
        int right = totalWeight;

        // Binary search for min valid capacity
        while (left < right){
            int mid = left + (right - left) / 2;

            int daysNeeded = 1; 
            int currentLoad = 0;

            // Check how many days are needed with this capacity
            for (int w : weights){
                if (currentLoad + w  > mid){
                    daysNeeded++;
                    currentLoad = 0;
                }

                currentLoad += w;
            }

            if (daysNeeded <= days){
                right = mid; 
            } else {
                left = mid + 1;
            }
        }

        return left; 
    }
}

// Binary search 
// Time Complexity: O(n log n)
// Space Complexity: O(1)