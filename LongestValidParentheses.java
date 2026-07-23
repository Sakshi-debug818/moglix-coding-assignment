import java.util.Stack;

public class LongestValidParentheses {

    public static int longestValidParentheses(String s) {
        Stack<Integer> indices = new Stack<>();
        indices.push(-1);

        int longest = 0;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            if (current == '(') {
                indices.push(i);
            } else {
                indices.pop();

                if (indices.isEmpty()) {
                    indices.push(i);
                } else {
                    int currentLength = i - indices.peek();
                    if (currentLength > longest) {
                        longest = currentLength;
                    }
                }
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        String[] testCases = {
                "(()",
                ")()())",
                "",
                "()(()",
                "()(())"
        };

        for (String test : testCases) {
            System.out.println("Input: \"" + test + "\"");
            System.out.println("Longest Valid Parentheses Length: "
                    + longestValidParentheses(test));
            System.out.println();
        }
    }
}