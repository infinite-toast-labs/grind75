package grind75.problems.medium;

import java.util.Arrays;

/**
 * LeetCode #56 - Merge Intervals
 *
 * Difficulty: Medium
 * Category:   Array, Sorting
 * Link:       https://leetcode.com/problems/merge-intervals/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an array of intervals where intervals[i] = [starti, endi], merge
 * all overlapping intervals, and return an array of the non-overlapping
 * intervals that cover all the intervals in the input.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  intervals = [[1,3],[2,6],[8,10],[15,18]]
 * Output: [[1,6],[8,10],[15,18]]
 * Explanation: Since intervals [1,3] and [2,6] overlap, merge them into
 *              [1,6].
 *
 * Input:  intervals = [[1,4],[4,5]]
 * Output: [[1,5]]
 * Explanation: Intervals [1,4] and [4,5] are considered overlapping.
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= intervals.length <= 10^4
 * - intervals[i].length == 2
 * - 0 <= starti <= endi <= 10^4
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
public class MergeIntervals {

    public int[][] merge(int[][] intervals) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        MergeIntervals solution = new MergeIntervals();
        int[][] result = solution.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}});
        System.out.println("Input:    intervals = [[1,3],[2,6],[8,10],[15,18]]");
        System.out.println("Output:   " + Arrays.deepToString(result));
        System.out.println("Expected: [[1,6],[8,10],[15,18]]");
    }
}
