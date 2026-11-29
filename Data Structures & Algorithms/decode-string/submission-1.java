class Solution {
    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();

        StringBuilder current = new StringBuilder();
        int k = 0;

        for (char c : s.toCharArray()) {

            // Read the repeat count
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            }

            // Save the current state before entering brackets
            else if (c == '[') {
                countStack.push(k);
                stringStack.push(current);

                current = new StringBuilder();
                k = 0;
            }

            // Decode the current bracket section
            else if (c == ']') {
                int repeat = countStack.pop();
                StringBuilder previous = stringStack.pop();

                for (int i = 0; i < repeat; i++) {
                    previous.append(current);
                }

                current = previous;
            }

            // Append normal letters
            else {
                current.append(c);
            }
        }

        return current.toString();
    }
}

// Stack 

// m = length of decoded output
// n = encoded string length

// Time Complexity: O(m + n)
// Space Complexity:O(m + n)
// Each encoded character is processed once
// Stack require additional space