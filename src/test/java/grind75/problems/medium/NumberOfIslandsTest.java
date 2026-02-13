package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("BFS")
@Tag("DFS")
@Tag("Matrix")
@Tag("UnionFind")
@DisplayName("LeetCode #200 - Number of Islands")
class NumberOfIslandsTest {

    private NumberOfIslands solution;

    @BeforeEach
    void setUp() {
        solution = new NumberOfIslands();
    }

    @Test
    @DisplayName("Example 1: one large island → 1")
    void example1() {
        char[][] grid = {
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'}
        };
        assertEquals(1, solution.numIslands(grid));
    }

    @Test
    @DisplayName("Example 2: three islands → 3")
    void example2() {
        char[][] grid = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };
        assertEquals(3, solution.numIslands(grid));
    }

    @Test
    @DisplayName("All water: grid of '0's → 0")
    void allWater() {
        char[][] grid = {
                {'0', '0', '0'},
                {'0', '0', '0'}
        };
        assertEquals(0, solution.numIslands(grid));
    }

    @Test
    @DisplayName("All land: grid of '1's → 1")
    void allLand() {
        char[][] grid = {
                {'1', '1'},
                {'1', '1'}
        };
        assertEquals(1, solution.numIslands(grid));
    }

    @Test
    @DisplayName("Single cell land: grid=[['1']] → 1")
    void singleCellLand() {
        char[][] grid = {{'1'}};
        assertEquals(1, solution.numIslands(grid));
    }

    @Test
    @DisplayName("Single cell water: grid=[['0']] → 0")
    void singleCellWater() {
        char[][] grid = {{'0'}};
        assertEquals(0, solution.numIslands(grid));
    }

    @Test
    @DisplayName("Diagonal islands not connected: checkerboard → 4")
    void diagonalNotConnected() {
        char[][] grid = {
                {'1', '0', '1'},
                {'0', '1', '0'},
                {'1', '0', '1'}
        };
        assertEquals(5, solution.numIslands(grid));
    }
}
