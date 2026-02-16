package grind75.problems.medium;

/**
 * LeetCode #11 - Container With Most Water
 *
 * Difficulty: Medium
 * Category:   Array, Two Pointers, Greedy
 * Link:       https://leetcode.com/problems/container-with-most-water/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * You are given an integer array height of length n. There are n vertical lines
 * drawn such that the two endpoints of the ith line are (i, 0) and
 * (i, height[i]).
 *
 * Find two lines that together with the x-axis form a container, such that the
 * container contains the most water.
 *
 * Return the maximum amount of water a container can store.
 *
 * Notice that you may not slant the container.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  height = [1,8,6,2,5,4,8,3,7]
 * Output: 49
 * Explanation: The above vertical lines are represented by array
 * [1,8,6,2,5,4,8,3,7]. In this case, the max area of water the container can
 * contain is 49 (between indices 1 and 8).
 *
 * Input:  height = [1,1]
 * Output: 1
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - n == height.length
 * - 2 <= n <= 10^5
 * - 0 <= height[i] <= 10^4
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
public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        ContainerWithMostWater solution = new ContainerWithMostWater();
        int result = solution.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7});
        System.out.println("Input:    height = [1,8,6,2,5,4,8,3,7]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 49");
    }
}
