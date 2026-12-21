class Solution {
    public void reverseString(char[] s) {
        char[] tmp = new char[s.length];
        for (int i = s.length - 1 , j = 0; i >= 0 ; i--, j++){
            tmp[j] = s[i]; // put characters from the end in tmp array
        }

        for (int i = 0; i < s.length; i++){
            s[i] = tmp[i];
        }
    }
}

// Array 
// Time Complexity: O(n)
// Space Complexity: O(n)