package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Matrix")
@Tag("Simulation")
@DisplayName("LeetCode #54 - Spiral Matrix")
class SpiralMatrixTest {

    private SpiralMatrix solution;

    @BeforeEach
    void setUp() {
        solution = new SpiralMatrix();
    }

    @Test
    @DisplayName("Example 1: 3x3 matrix → [1,2,3,6,9,8,7,4,5]")
    void example1() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        assertEquals(List.of(1, 2, 3, 6, 9, 8, 7, 4, 5), solution.spiralOrder(matrix));
    }

    @Test
    @DisplayName("Example 2: 3x4 matrix → [1,2,3,4,8,12,11,10,9,5,6,7]")
    void example2() {
        int[][] matrix = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        assertEquals(List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7), solution.spiralOrder(matrix));
    }

    @Test
    @DisplayName("Single element: [[1]] → [1]")
    void singleElement() {
        int[][] matrix = {{1}};
        assertEquals(List.of(1), solution.spiralOrder(matrix));
    }

    @Test
    @DisplayName("Single row: [[1,2,3,4]] → [1,2,3,4]")
    void singleRow() {
        int[][] matrix = {{1, 2, 3, 4}};
        assertEquals(List.of(1, 2, 3, 4), solution.spiralOrder(matrix));
    }

    @Test
    @DisplayName("Single column: [[1],[2],[3]] → [1,2,3]")
    void singleColumn() {
        int[][] matrix = {{1}, {2}, {3}};
        assertEquals(List.of(1, 2, 3), solution.spiralOrder(matrix));
    }

    @Test
    @DisplayName("2x2 matrix: [[1,2],[3,4]] → [1,2,4,3]")
    void twoByTwo() {
        int[][] matrix = {{1, 2}, {3, 4}};
        assertEquals(List.of(1, 2, 4, 3), solution.spiralOrder(matrix));
    }

    @Test
    @DisplayName("4x3 matrix: taller than wide")
    void tallerThanWide() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}, {10, 11, 12}};
        assertEquals(List.of(1, 2, 3, 6, 9, 12, 11, 10, 7, 4, 5, 8), solution.spiralOrder(matrix));
    }
}
