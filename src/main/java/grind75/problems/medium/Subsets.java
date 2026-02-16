package grind75.problems.medium;

import java.util.List;

/**
 * LeetCode #78 - Subsets
 *
 * Difficulty: Medium
 * Category:   Array, Backtracking, Bit Manipulation
 * Link:       https://leetcode.com/problems/subsets/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an integer array nums of unique elements, return all possible subsets
 * (the power set).
 *
 * The solution set must not contain duplicate subsets. Return the solution in
 * any order.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  nums = [1,2,3]
 * Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
 *
 * Input:  nums = [0]
 * Output: [[],[0]]
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= nums.length <= 10
 * - -10 <= nums[i] <= 10
 * - All the numbers of nums are unique.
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
public class Subsets {

    public List<List<Integer>> subsets(int[] nums) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        Subsets solution = new Subsets();
        List<List<Integer>> result = solution.subsets(new int[]{1, 2, 3});
        System.out.println("Input:    nums = [1,2,3]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]");
    }
}
