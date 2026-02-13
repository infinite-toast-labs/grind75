package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("BFS")
@Tag("Matrix")
@DisplayName("LeetCode #994 - Rotting Oranges")
class RottingOrangesTest {

    private RottingOranges solution;

    @BeforeEach
    void setUp() {
        solution = new RottingOranges();
    }

    @Test
    @DisplayName("Example 1: grid=[[2,1,1],[1,1,0],[0,1,1]] → 4")
    void example1() {
        assertEquals(4, solution.orangesRotting(new int[][]{
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        }));
    }

    @Test
    @DisplayName("Example 2: grid=[[2,1,1],[0,1,1],[1,0,1]] → -1")
    void example2() {
        assertEquals(-1, solution.orangesRotting(new int[][]{
                {2, 1, 1},
                {0, 1, 1},
                {1, 0, 1}
        }));
    }

    @Test
    @DisplayName("Example 3: grid=[[0,2]] → 0")
    void example3() {
        assertEquals(0, solution.orangesRotting(new int[][]{{0, 2}}));
    }

    @Test
    @DisplayName("No oranges: grid=[[0]] → 0")
    void noOranges() {
        assertEquals(0, solution.orangesRotting(new int[][]{{0}}));
    }

    @Test
    @DisplayName("Already all rotten: grid=[[2,2],[2,2]] → 0")
    void alreadyAllRotten() {
        assertEquals(0, solution.orangesRotting(new int[][]{
                {2, 2},
                {2, 2}
        }));
    }

    @Test
    @DisplayName("Single fresh orange unreachable: grid=[[1]] → -1")
    void singleFreshUnreachable() {
        assertEquals(-1, solution.orangesRotting(new int[][]{{1}}));
    }

    @Test
    @DisplayName("Multiple rotten sources: grid=[[2,1,0,1,2]] → 1")
    void multipleRottenSources() {
        assertEquals(1, solution.orangesRotting(new int[][]{{2, 1, 0, 1, 2}}));
    }
}
