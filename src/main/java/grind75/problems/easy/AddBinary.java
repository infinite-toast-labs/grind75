package grind75.problems.easy;

import java.util.Arrays;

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
public class AddBinary {

    public int manualBinaryStringToInt(String bin) {
        int sum = 0;
        for (int i = 0; i < bin.length(); i ++) {
            int coefficient = Character.getNumericValue(bin.charAt(i));
            System.out.println("coef: " + coefficient);
            int power = bin.length() - i - 1;
            double x  = Math.pow((double)2, (double)power);
            sum = sum + ( coefficient * (int)x);
        }
        return sum;
    }


    public String manualIntToBinary(int a) {
        if (a == 0) {
            return "0";
        }
        int dividend = a;
        // the base/radix
        int divisor = 2;
        int quotient = -1;
        String bin = "";
        while(dividend != 0) {
            int remainder = dividend % divisor;
            bin = String.valueOf(remainder) + bin;
            dividend = dividend / divisor;
        }
        System.out.println("bin");
        return bin;
    }


    public int[] halfAdder(int binaryA, int binaryB) {
        int logicXor = binaryA ^ binaryB;
        int logicAnd = binaryA & binaryB;

        int halfAdderRes[] = {logicXor, logicAnd};
        return halfAdderRes;
    }

    public int[] fullAdder(int binaryA, int binaryB, int binaryCarry) {
        int[] halfAdderOneRes = halfAdder(binaryA, binaryB);
        int[] halfAdderTwoRes = halfAdder(halfAdderOneRes[0], binaryCarry);

        int fullAdderS = halfAdderTwoRes[0];
        int fullAdderC = halfAdderOneRes[1] | halfAdderTwoRes[1];
        return new int[] {fullAdderS, fullAdderC};
    }


    public String addBinary(String a, String b) {
        String aPadded = a;
        String bPadded = b;

        int maxLen = Math.max(aPadded.length(), bPadded.length());
        System.out.println("maxlen: " + maxLen);
        if (a.length() < maxLen) {
            aPadded = String.format("%" + maxLen + "s", a).replace(' ', '0');
        }
        System.out.println("aPadded: " + aPadded);

        if (b.length() < maxLen) {
            bPadded = String.format("%" + maxLen + "s", b).replace(' ', '0');
        }
        System.out.println("bPadded: " + bPadded);

        int index = aPadded.length() - 1;
        int carry = 0;
        String finalRes = "";
        do {
            int addendOne = Character.getNumericValue(aPadded.charAt(index));
            int addendTwo = Character.getNumericValue(bPadded.charAt(index));
            System.out.println(String.format("Adding %d and %d", addendOne, addendTwo));
            int[] fullAdderRes = fullAdder(addendOne, addendTwo, carry);
            finalRes = String.valueOf(fullAdderRes[0]) + finalRes;
            carry = fullAdderRes[1];
            index--;
        } while (index != -1);

        if (carry == 1) {
            finalRes = "1" + finalRes;
        }

        return finalRes;
    }

    public static void main(String[] args) {
        AddBinary solution = new AddBinary();
        String result = solution.addBinary("1010", "1011");
        System.out.println("Input:    a = \"1010\", b = \"1011\"");
        System.out.println("Output:   \"" + result + "\"");
        System.out.println("Expected: \"10101\"");
    }
}
