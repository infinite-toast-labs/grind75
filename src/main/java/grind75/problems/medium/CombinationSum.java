package grind75.problems.medium;

import java.util.List;

/**
 * LeetCode #39 - Combination Sum
 *
 * Difficulty: Medium
 * Category:   Array, Backtracking
 * Link:       https://leetcode.com/problems/combination-sum/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an array of distinct integers candidates and a target integer target,
 * return a list of all unique combinations of candidates where the chosen
 * numbers sum to target. You may return the combinations in any order.
 *
 * The same number may be chosen from candidates an unlimited number of times.
 * Two combinations are unique if the frequency of at least one of the chosen
 * numbers is different.
 *
 * The test cases are generated such that the number of unique combinations
 * that sum up to target is less than 150 combinations for the given input.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  candidates = [2,3,6,7], target = 7
 * Output: [[2,2,3],[7]]
 * Explanation: 2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can
 *              be used multiple times. 7 is a candidate, and 7 = 7. These
 *              are the only two combinations.
 *
 * Input:  candidates = [2,3,5], target = 8
 * Output: [[2,2,2,2],[2,3,3],[3,5]]
 *
 * Input:  candidates = [2], target = 1
 * Output: []
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= candidates.length <= 30
 * - 2 <= candidates[i] <= 40
 * - All elements of candidates are distinct.
 * - 1 <= target <= 40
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
public class CombinationSum {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        CombinationSum solution = new CombinationSum();
        List<List<Integer>> result = solution.combinationSum(new int[]{2, 3, 6, 7}, 7);
        System.out.println("Input:    candidates = [2,3,6,7], target = 7");
        System.out.println("Output:   " + result);
        System.out.println("Expected: [[2,2,3],[7]]");
    }
}
