class Solution {
    public int shipWithinDays(int[] weights, int days) {

        // Find the smallest possible capacity
        int maxWeight = 0;
        int totalWeight = 0;

        for (int w : weights) {
            maxWeight = Math.max(maxWeight, w);
            totalWeight += w;
        }

        // Try every capacity
        for (int capacity = maxWeight; capacity <= totalWeight; capacity++) {

            int daysNeeded = 1;
            int currentLoad = 0;

            for (int w : weights) {
                if (currentLoad + w > capacity) {
                    daysNeeded++;
                    currentLoad = 0;
                }
                currentLoad += w;
            }

            if (daysNeeded <= days) {
                return capacity;
            }
        }

        return totalWeight;
    }
}

// Brute Force
// Time Complexity: O(n2)
// Space Complexity: O(1)