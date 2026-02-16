package grind75.problems.medium;

/**
 * LeetCode #79 - Word Search
 *
 * Difficulty: Medium
 * Category:   Array, Backtracking, Matrix
 * Link:       https://leetcode.com/problems/word-search/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an m x n grid of characters board and a string word, return true if
 * word exists in the grid.
 *
 * The word can be constructed from letters of sequentially adjacent cells,
 * where adjacent cells are horizontally or vertically neighboring. The same
 * letter cell may not be used more than once.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
 * Output: true
 *
 * Input:  board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "SEE"
 * Output: true
 *
 * Input:  board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCB"
 * Output: false
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - m == board.length
 * - n == board[i].length
 * - 1 <= m, n <= 6
 * - 1 <= word.length <= 15
 * - board and word consists of only lowercase and uppercase English letters.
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
public class WordSearch {

    public boolean exist(char[][] board, String word) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        WordSearch solution = new WordSearch();
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        boolean result = solution.exist(board, "ABCCED");
        System.out.println("Input:    board = [[A,B,C,E],[S,F,C,S],[A,D,E,E]], word = \"ABCCED\"");
        System.out.println("Output:   " + result);
        System.out.println("Expected: true");
    }
}
