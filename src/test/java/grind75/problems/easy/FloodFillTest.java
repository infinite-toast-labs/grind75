package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("BFS")
@Tag("DFS")
@Tag("Matrix")
@DisplayName("LeetCode #733 - Flood Fill")
class FloodFillTest {

    private FloodFill solution;

    @BeforeEach
    void setUp() {
        solution = new FloodFill();
    }

    @Test
    @DisplayName("Example 1: image=[[1,1,1],[1,1,0],[1,0,1]], sr=1, sc=1, color=2 -> [[2,2,2],[2,2,0],[2,0,1]]")
    void example1() {
        int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        int[][] expected = {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}};
        assertArrayEquals(expected, solution.floodFill(image, 1, 1, 2));
    }

    @Test
    @DisplayName("Example 2: same color fill -> no change")
    void example2() {
        int[][] image = {{0, 0, 0}, {0, 0, 0}};
        int[][] expected = {{0, 0, 0}, {0, 0, 0}};
        assertArrayEquals(expected, solution.floodFill(image, 0, 0, 0));
    }

    @Test
    @DisplayName("Single pixel: image=[[1]], sr=0, sc=0, color=2 -> [[2]]")
    void singlePixel() {
        int[][] image = {{1}};
        int[][] expected = {{2}};
        assertArrayEquals(expected, solution.floodFill(image, 0, 0, 2));
    }

    @Test
    @DisplayName("Corner start: fill from top-left corner")
    void cornerStart() {
        int[][] image = {{0, 0, 0}, {0, 1, 1}};
        int[][] expected = {{3, 3, 3}, {3, 1, 1}};
        assertArrayEquals(expected, solution.floodFill(image, 0, 0, 3));
    }

    @Test
    @DisplayName("No spread: isolated pixel surrounded by different colors")
    void noSpread() {
        int[][] image = {{0, 1, 0}, {1, 1, 1}, {0, 1, 0}};
        int[][] expected = {{0, 2, 0}, {2, 2, 2}, {0, 2, 0}};
        assertArrayEquals(expected, solution.floodFill(image, 1, 1, 2));
    }

    @Test
    @DisplayName("Full grid same color: entire grid is filled")
    void fullGridSameColor() {
        int[][] image = {{1, 1}, {1, 1}};
        int[][] expected = {{3, 3}, {3, 3}};
        assertArrayEquals(expected, solution.floodFill(image, 0, 0, 3));
    }
}
