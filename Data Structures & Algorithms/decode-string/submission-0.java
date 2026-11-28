class Solution {
    int index = 0;

    public String decodeString(String s) {
        return decode(s);
    }

    private String decode(String s) {

        StringBuilder result = new StringBuilder();

        while (index < s.length()) {

            char c = s.charAt(index);

            // If we encounter a closing bracket,
            // finish decoding the current substring
            if (c == ']') {
                index++;
                return result.toString();
            }

            // If we encounter a digit
            else if (Character.isDigit(c)) {

                int k = 0;

                // Read the complete repeat count
                while (index < s.length() &&
                       Character.isDigit(s.charAt(index))) {
                    k = k * 10 + (s.charAt(index) - '0');
                    index++;
                }

                // Skip the opening bracket '['
                index++;

                // Recursively decode the content inside brackets
                String decoded = decode(s);

                // Repeat the decoded string k times
                for (int i = 0; i < k; i++) {
                    result.append(decoded);
                }
            }

            // If we encounter a letter
            else {
                result.append(c);
                index++;
            }
        }

        return result.toString();
    }
}

// Recursion 

// m = length of decoded output

// Time Complexity: O(m)
// Every character in decoded output must be generated

// Space Complexity:O(m +d)
// Output storage and recursive call stack, where d = nesting depth