package grind75.problems.easy;

/**
 * LeetCode #169 - Majority Element
 *
 * Difficulty: Easy
 * Category:   Array, Hash Table, Sorting
 * Link:       https://leetcode.com/problems/majority-element/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an array nums of size n, return the majority element.
 *
 * The majority element is the element that appears more than ⌊n / 2⌋ times.
 * You may assume that the majority element always exists in the array.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  nums = [3,2,3]
 * Output: 3
 *
 * Input:  nums = [2,2,1,1,1,2,2]
 * Output: 2
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - n == nums.length
 * - 1 <= n <= 5 * 10^4
 * - -10^9 <= nums[i] <= 10^9
 *
 * Follow-up: Could you solve the problem in linear time and in O(1) space?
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
public class MajorityElement {

    public int majorityElement(int[] nums) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        MajorityElement solution = new MajorityElement();
        int result = solution.majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2});
        System.out.println("Input:    nums = [2,2,1,1,1,2,2]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 2");
    }
}
