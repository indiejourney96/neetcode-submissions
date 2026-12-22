class Solution {
    public boolean isPalindrome(String s) {
        int l = 0; int r = s.length() - 1;

        while (l < r){
            while (l < r && !isValidAlpha(s.charAt(l))){
                l++;
            }

            while (r > l && !isValidAlpha(s.charAt(r))){
                r--;
            }

            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))){
                return false;
            }

            l++; r--;
        }
        return true;
    }

    public boolean isValidAlpha(char c){
        if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')){
            return true;
        }

        return false;
    }
}
