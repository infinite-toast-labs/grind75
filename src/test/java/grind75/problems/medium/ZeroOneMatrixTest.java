package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("BFS")
@Tag("Matrix")
@Tag("DynamicProgramming")
@DisplayName("LeetCode #542 - 01 Matrix")
class ZeroOneMatrixTest {

    private ZeroOneMatrix solution;

    @BeforeEach
    void setUp() {
        solution = new ZeroOneMatrix();
    }

    @Test
    @DisplayName("Example 1: mat=[[0,0,0],[0,1,0],[0,0,0]] → [[0,0,0],[0,1,0],[0,0,0]]")
    void example1() {
        int[][] result = solution.updateMatrix(new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}
        });
        assertArrayEquals(new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}
        }, result);
    }

    @Test
    @DisplayName("Example 2: mat=[[0,0,0],[0,1,0],[1,1,1]] → [[0,0,0],[0,1,0],[1,2,1]]")
    void example2() {
        int[][] result = solution.updateMatrix(new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {1, 1, 1}
        });
        assertArrayEquals(new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {1, 2, 1}
        }, result);
    }

    @Test
    @DisplayName("All zeros: mat=[[0,0],[0,0]] → [[0,0],[0,0]]")
    void allZeros() {
        int[][] result = solution.updateMatrix(new int[][]{
                {0, 0},
                {0, 0}
        });
        assertArrayEquals(new int[][]{
                {0, 0},
                {0, 0}
        }, result);
    }

    @Test
    @DisplayName("Single cell zero: mat=[[0]] → [[0]]")
    void singleZero() {
        int[][] result = solution.updateMatrix(new int[][]{{0}});
        assertArrayEquals(new int[][]{{0}}, result);
    }

    @Test
    @DisplayName("Corner zero: mat=[[1,1],[1,0]] → [[2,1],[1,0]]")
    void cornerZero() {
        int[][] result = solution.updateMatrix(new int[][]{
                {1, 1},
                {1, 0}
        });
        assertArrayEquals(new int[][]{
                {2, 1},
                {1, 0}
        }, result);
    }

    @Test
    @DisplayName("Single row: mat=[[1,0,1,1,0,1]] → [[1,0,1,1,0,1]]")
    void singleRow() {
        int[][] result = solution.updateMatrix(new int[][]{{1, 0, 1, 1, 0, 1}});
        assertArrayEquals(new int[][]{{1, 0, 1, 1, 0, 1}}, result);
    }
}
