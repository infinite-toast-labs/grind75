package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Math")
@Tag("DynamicProgramming")
@DisplayName("LeetCode #62 - Unique Paths")
class UniquePathsTest {

    private UniquePaths solution;

    @BeforeEach
    void setUp() {
        solution = new UniquePaths();
    }

    @Test
    @DisplayName("Example 1: m=3, n=7 → 28")
    void example1() {
        assertEquals(28, solution.uniquePaths(3, 7));
    }

    @Test
    @DisplayName("Example 2: m=3, n=2 → 3")
    void example2() {
        assertEquals(3, solution.uniquePaths(3, 2));
    }

    @Test
    @DisplayName("1x1 grid: m=1, n=1 → 1")
    void singleCell() {
        assertEquals(1, solution.uniquePaths(1, 1));
    }

    @Test
    @DisplayName("Single row: m=1, n=5 → 1")
    void singleRow() {
        assertEquals(1, solution.uniquePaths(1, 5));
    }

    @Test
    @DisplayName("Single column: m=5, n=1 → 1")
    void singleColumn() {
        assertEquals(1, solution.uniquePaths(5, 1));
    }

    @Test
    @DisplayName("Square grid: m=3, n=3 → 6")
    void squareGrid() {
        assertEquals(6, solution.uniquePaths(3, 3));
    }

    @Test
    @DisplayName("Larger grid: m=7, n=3 → 28 (symmetric)")
    void symmetry() {
        assertEquals(28, solution.uniquePaths(7, 3));
    }
}
