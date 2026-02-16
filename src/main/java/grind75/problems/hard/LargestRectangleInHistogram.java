package grind75.problems.hard;

/**
 * LeetCode #84 - Largest Rectangle in Histogram
 *
 * Difficulty: Hard
 * Category:   Array, Stack, Monotonic Stack
 * Link:       https://leetcode.com/problems/largest-rectangle-in-histogram/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an array of integers heights representing the histogram's bar height
 * where the width of each bar is 1, return the area of the largest rectangle
 * in the histogram.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  heights = [2,1,5,6,2,3]
 * Output: 10
 * Explanation: The largest rectangle has an area of 10 units, formed by
 * heights[2] and heights[3] (5 and 6) with width 2.
 *
 * Input:  heights = [2,4]
 * Output: 4
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= heights.length <= 10^5
 * - 0 <= heights[i] <= 10^4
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
public class LargestRectangleInHistogram {

    public int largestRectangleArea(int[] heights) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        LargestRectangleInHistogram solution = new LargestRectangleInHistogram();
        int result = solution.largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3});
        System.out.println("Input:    heights = [2,1,5,6,2,3]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 10");
    }
}
