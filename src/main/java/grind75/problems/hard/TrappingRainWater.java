package grind75.problems.hard;

/**
 * LeetCode #42 - Trapping Rain Water
 *
 * Difficulty: Hard
 * Category:   Array, Two Pointers, Dynamic Programming, Stack, Monotonic Stack
 * Link:       https://leetcode.com/problems/trapping-rain-water/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given n non-negative integers representing an elevation map where the width
 * of each bar is 1, compute how much water it can trap after raining.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  height = [0,1,0,2,1,0,1,3,2,1,2,1]
 * Output: 6
 * Explanation: The elevation map is represented by array [0,1,0,2,1,0,1,3,2,1,2,1].
 * In this case, 6 units of rain water are being trapped.
 *
 * Input:  height = [4,2,0,3,2,5]
 * Output: 9
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - n == height.length
 * - 1 <= n <= 2 * 10^4
 * - 0 <= height[i] <= 10^5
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
public class TrappingRainWater {

    public int trap(int[] height) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        TrappingRainWater solution = new TrappingRainWater();
        int result = solution.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1});
        System.out.println("Input:    height = [0,1,0,2,1,0,1,3,2,1,2,1]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 6");
    }
}
