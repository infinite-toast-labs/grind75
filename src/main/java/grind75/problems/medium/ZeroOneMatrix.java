package grind75.problems.medium;

import java.util.Arrays;

/**
 * LeetCode #542 - 01 Matrix
 *
 * Difficulty: Medium
 * Category:   Array, BFS, Matrix, Dynamic Programming
 * Link:       https://leetcode.com/problems/01-matrix/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an m x n binary matrix mat, return the distance of the nearest 0
 * for each cell.
 *
 * The distance between two adjacent cells is 1.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  mat = [[0,0,0],[0,1,0],[0,0,0]]
 * Output: [[0,0,0],[0,1,0],[0,0,0]]
 *
 * Input:  mat = [[0,0,0],[0,1,0],[1,1,1]]
 * Output: [[0,0,0],[0,1,0],[1,2,1]]
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - m == mat.length
 * - n == mat[i].length
 * - 1 <= m, n <= 10^4
 * - 1 <= m * n <= 10^4
 * - mat[i][j] is either 0 or 1.
 * - There is at least one 0 in mat.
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
public class ZeroOneMatrix {

    public int[][] updateMatrix(int[][] mat) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        ZeroOneMatrix solution = new ZeroOneMatrix();
        int[][] result = solution.updateMatrix(new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 1, 1}});
        System.out.println("Input:    mat = [[0,0,0],[0,1,0],[1,1,1]]");
        System.out.println("Output:   " + Arrays.deepToString(result));
        System.out.println("Expected: [[0,0,0],[0,1,0],[1,2,1]]");
    }
}
