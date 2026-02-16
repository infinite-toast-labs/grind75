package grind75.problems.medium;

import java.util.List;

/**
 * LeetCode #46 - Permutations
 *
 * Difficulty: Medium
 * Category:   Array, Backtracking
 * Link:       https://leetcode.com/problems/permutations/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an array nums of distinct integers, return all the possible
 * permutations. You can return the answer in any order.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  nums = [1,2,3]
 * Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 *
 * Input:  nums = [0,1]
 * Output: [[0,1],[1,0]]
 *
 * Input:  nums = [1]
 * Output: [[1]]
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= nums.length <= 6
 * - -10 <= nums[i] <= 10
 * - All the integers of nums are unique.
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
public class Permutations {

    public List<List<Integer>> permute(int[] nums) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        Permutations solution = new Permutations();
        List<List<Integer>> result = solution.permute(new int[]{1, 2, 3});
        System.out.println("Input:    nums = [1,2,3]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]");
    }
}
