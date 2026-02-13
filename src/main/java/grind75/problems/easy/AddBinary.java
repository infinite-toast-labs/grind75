package grind75.problems.easy;

/**
 * LeetCode #67 - Add Binary
 *
 * Difficulty: Easy
 * Category:   String, Math, Bit Manipulation
 * Link:       https://leetcode.com/problems/add-binary/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given two binary strings a and b, return their sum as a binary string.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  a = "11", b = "1"
 * Output: "100"
 *
 * Input:  a = "1010", b = "1011"
 * Output: "10101"
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= a.length, b.length <= 10^4
 * - a and b consist only of '0' or '1' characters.
 * - Each string does not contain leading zeros except for the zero itself.
 */
public class AddBinary {

    public String addBinary(String a, String b) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        AddBinary solution = new AddBinary();
        String result = solution.addBinary("1010", "1011");
        System.out.println("Input:    a = \"1010\", b = \"1011\"");
        System.out.println("Output:   \"" + result + "\"");
        System.out.println("Expected: \"10101\"");
    }
}
