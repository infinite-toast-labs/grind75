package grind75.problems.easy;

/**
 * LeetCode #20 - Valid Parentheses
 *
 * Difficulty: Easy
 * Category:   String, Stack
 * Link:       https://leetcode.com/problems/valid-parentheses/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given a string s containing just the characters '(', ')', '{', '}', '['
 * and ']', determine if the input string is valid.
 *
 * An input string is valid if:
 * 1. Open brackets must be closed by the same type of brackets.
 * 2. Open brackets must be closed in the correct order.
 * 3. Every close bracket has a corresponding open bracket of the same type.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  s = "()"
 * Output: true
 *
 * Input:  s = "()[]{}"
 * Output: true
 *
 * Input:  s = "(]"
 * Output: false
 *
 * Input:  s = "([])"
 * Output: true
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 * - s consists of parentheses only '()[]{}'.
 *
 * ─────────────────────────────────────────────
 * Notes:
 *
 * Intuition:
 *
 *
 * Approach:
 *
 *
 * Complexity:
 * - Time:
 * - Space:
 */
public class ValidParentheses {

    public boolean isValid(String s) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        ValidParentheses solution = new ValidParentheses();
        boolean result = solution.isValid("()[]{}");
        System.out.println("Input:    s = \"()[]{}\"");
        System.out.println("Output:   " + result);
        System.out.println("Expected: true");
    }
}
