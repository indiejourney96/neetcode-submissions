class Solution {
    public int mySqrt(int x) {
        if (x == 0){
            return 0;
        }

        int res = 0;
        int l = 0; 
        int r = x; 

        while (l <= r){
            int mid = l + (r - l)/2; 
            if ((long) mid * mid > x){
                r = mid - 1; 
            } else if ((long) mid * mid < x){
                l = mid + 1; 
                res = mid; // update res with value nearest to sqrt(x)
            } else {
                return mid;
            }
        }
        
        return res;
    }
}

// Binary Search 
// Time Complexity: O(log n)
// Space Complexity: O(1)