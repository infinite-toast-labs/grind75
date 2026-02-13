package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Backtracking")
@Tag("Matrix")
@DisplayName("LeetCode #79 - Word Search")
class WordSearchTest {

    private WordSearch solution;

    @BeforeEach
    void setUp() {
        solution = new WordSearch();
    }

    @Test
    @DisplayName("Example 1: board with \"ABCCED\" → true")
    void example1() {
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        assertTrue(solution.exist(board, "ABCCED"));
    }

    @Test
    @DisplayName("Example 2: board with \"SEE\" → true")
    void example2() {
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        assertTrue(solution.exist(board, "SEE"));
    }

    @Test
    @DisplayName("Example 3: board with \"ABCB\" → false (cannot reuse cell)")
    void example3() {
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        assertFalse(solution.exist(board, "ABCB"));
    }

    @Test
    @DisplayName("Single cell match: [[a]], word=\"a\" → true")
    void singleCellMatch() {
        char[][] board = {{'a'}};
        assertTrue(solution.exist(board, "a"));
    }

    @Test
    @DisplayName("Single cell no match: [[a]], word=\"b\" → false")
    void singleCellNoMatch() {
        char[][] board = {{'a'}};
        assertFalse(solution.exist(board, "b"));
    }

    @Test
    @DisplayName("Word not in grid at all: board with \"XYZ\" → false")
    void wordNotInGrid() {
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        assertFalse(solution.exist(board, "XYZ"));
    }

    @Test
    @DisplayName("Full board traversal: [[A,B],[C,D]], word=\"ABDC\" → true")
    void fullBoardTraversal() {
        char[][] board = {{'A', 'B'}, {'C', 'D'}};
        assertTrue(solution.exist(board, "ABDC"));
    }
}
