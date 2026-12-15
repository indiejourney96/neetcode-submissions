class Solution {
    public boolean validPalindrome(String s) {
        if (isPalindrome(s)){
            return true; // check if string is palindrome
        }

        for (int i = 0; i < s.length(); i++){
            String newString = s.substring(0, i) + s.substring(i + 1);
            // Cuts the character at index i and joins left and right substring

            if (isPalindrome(newString)){ // check if new string is a palindrome
                return true;
            }
        }

        return false; 
    }

    private boolean isPalindrome(String s){
        int l = 0; 
        int r = s.length() - 1; 
        while (l < r){
            if (s.charAt(l) != s.charAt(r)){
                return false; 
            }

            l++; 
            r--;
        }
        return true;
    }
}

// Brute Force
// Time Complexity: O(n2)
// Space Complexity: O(n)