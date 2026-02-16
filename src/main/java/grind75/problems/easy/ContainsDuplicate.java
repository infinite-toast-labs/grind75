package grind75.problems.easy;

/**
 * LeetCode #217 - Contains Duplicate
 *
 * Difficulty: Easy
 * Category:   Array, Hash Table, Sorting
 * Link:       https://leetcode.com/problems/contains-duplicate/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an integer array nums, return true if any value appears at least
 * twice in the array, and return false if every element is distinct.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  nums = [1,2,3,1]
 * Output: true
 *
 * Input:  nums = [1,2,3,4]
 * Output: false
 *
 * Input:  nums = [1,1,1,3,3,4,3,2,4,2]
 * Output: true
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 * - -10^9 <= nums[i] <= 10^9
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
public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        ContainsDuplicate solution = new ContainsDuplicate();
        boolean result = solution.containsDuplicate(new int[]{1, 2, 3, 1});
        System.out.println("Input:    nums = [1,2,3,1]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: true");
    }
}
