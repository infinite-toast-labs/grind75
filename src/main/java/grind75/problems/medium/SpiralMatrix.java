package grind75.problems.medium;

import java.util.List;

/**
 * LeetCode #54 - Spiral Matrix
 *
 * Difficulty: Medium
 * Category:   Array, Matrix, Simulation
 * Link:       https://leetcode.com/problems/spiral-matrix/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an m x n matrix, return all elements of the matrix in spiral order.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  matrix = [[1,2,3],[4,5,6],[7,8,9]]
 * Output: [1,2,3,6,9,8,7,4,5]
 *
 * Input:  matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
 * Output: [1,2,3,4,8,12,11,10,9,5,6,7]
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - m == matrix.length
 * - n == matrix[i].length
 * - 1 <= m, n <= 10
 * - -100 <= matrix[i][j] <= 100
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
public class SpiralMatrix {

    public List<Integer> spiralOrder(int[][] matrix) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        SpiralMatrix solution = new SpiralMatrix();
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        List<Integer> result = solution.spiralOrder(matrix);
        System.out.println("Input:    matrix = [[1,2,3],[4,5,6],[7,8,9]]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: [1, 2, 3, 6, 9, 8, 7, 4, 5]");
    }
}
