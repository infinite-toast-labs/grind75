package grind75.problems.medium;

import java.util.Arrays;

/**
 * LeetCode #973 - K Closest Points to Origin
 *
 * Difficulty: Medium
 * Category:   Array, Math, Sorting, Heap
 * Link:       https://leetcode.com/problems/k-closest-points-to-origin/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an array of points where points[i] = [xi, yi] represents a point on
 * the X-Y plane and an integer k, return the k closest points to the origin
 * (0, 0).
 *
 * The distance between two points on the X-Y plane is the Euclidean distance
 * (i.e., sqrt((x1 - x2)^2 + (y1 - y2)^2)).
 *
 * You may return the answer in any order. The answer is guaranteed to be
 * unique (except for the order that it is in).
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  points = [[1,3],[-2,2]], k = 1
 * Output: [[-2,2]]
 * Explanation: The distance between (1,3) and the origin is sqrt(10).
 *              The distance between (-2,2) and the origin is sqrt(8).
 *              Since sqrt(8) < sqrt(10), (-2,2) is closer to the origin.
 *              We only want the closest k = 1 points, so the answer is [[-2,2]].
 *
 * Input:  points = [[3,3],[5,-1],[-2,4]], k = 2
 * Output: [[3,3],[-2,4]]
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= k <= points.length <= 10^4
 * - -10^4 <= xi, yi <= 10^4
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
public class KClosestPointsToOrigin {

    public int[][] kClosest(int[][] points, int k) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        KClosestPointsToOrigin solution = new KClosestPointsToOrigin();
        int[][] result = solution.kClosest(new int[][]{{1, 3}, {-2, 2}}, 1);
        System.out.println("Input:    points = [[1,3],[-2,2]], k = 1");
        System.out.println("Output:   " + Arrays.deepToString(result));
        System.out.println("Expected: [[-2,2]]");
    }
}
