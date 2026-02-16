package grind75.problems.medium;

import java.util.Arrays;

/**
 * LeetCode #75 - Sort Colors
 *
 * Difficulty: Medium
 * Category:   Array, Two Pointers, Sorting
 * Link:       https://leetcode.com/problems/sort-colors/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an array nums with n objects colored red, white, or blue, sort them
 * in-place so that objects of the same color are adjacent, with the colors in
 * the order red, white, and blue.
 *
 * We will use the integers 0, 1, and 2 to represent the color red, white, and
 * blue, respectively.
 *
 * You must solve this problem without using the library's sort function.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  nums = [2,0,2,1,1,0]
 * Output: [0,0,1,1,2,2]
 *
 * Input:  nums = [2,0,1]
 * Output: [0,1,2]
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - n == nums.length
 * - 1 <= n <= 300
 * - nums[i] is either 0, 1, or 2.
 *
 * Follow up: Could you come up with a one-pass algorithm using only constant
 * extra space?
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
public class SortColors {

    public void sortColors(int[] nums) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        SortColors solution = new SortColors();
        int[] nums = {2, 0, 2, 1, 1, 0};
        solution.sortColors(nums);
        System.out.println("Input:    nums = [2,0,2,1,1,0]");
        System.out.println("Output:   " + Arrays.toString(nums));
        System.out.println("Expected: [0, 0, 1, 1, 2, 2]");
    }
}
