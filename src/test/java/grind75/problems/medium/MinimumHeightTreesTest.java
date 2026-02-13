package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("BFS")
@Tag("DFS")
@Tag("Graph")
@Tag("TopologicalSort")
@DisplayName("LeetCode #310 - Minimum Height Trees")
class MinimumHeightTreesTest {

    private MinimumHeightTrees solution;

    @BeforeEach
    void setUp() {
        solution = new MinimumHeightTrees();
    }

    private List<Integer> sorted(List<Integer> list) {
        List<Integer> copy = new ArrayList<>(list);
        Collections.sort(copy);
        return copy;
    }

    @Test
    @DisplayName("Example 1: n=4, star graph → [1]")
    void example1() {
        List<Integer> result = solution.findMinHeightTrees(4, new int[][]{{1, 0}, {1, 2}, {1, 3}});
        assertEquals(List.of(1), sorted(result));
    }

    @Test
    @DisplayName("Example 2: n=6, edges=[[3,0],[3,1],[3,2],[3,4],[5,4]] → [3,4]")
    void example2() {
        List<Integer> result = solution.findMinHeightTrees(6,
                new int[][]{{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}});
        assertEquals(List.of(3, 4), sorted(result));
    }

    @Test
    @DisplayName("Single node: n=1 → [0]")
    void singleNode() {
        List<Integer> result = solution.findMinHeightTrees(1, new int[][]{});
        assertEquals(List.of(0), sorted(result));
    }

    @Test
    @DisplayName("Two nodes: n=2 → [0,1]")
    void twoNodes() {
        List<Integer> result = solution.findMinHeightTrees(2, new int[][]{{0, 1}});
        assertEquals(List.of(0, 1), sorted(result));
    }

    @Test
    @DisplayName("Linear graph: n=5, path 0-1-2-3-4 → [2]")
    void linearGraph() {
        List<Integer> result = solution.findMinHeightTrees(5,
                new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}});
        assertEquals(List.of(2), sorted(result));
    }

    @Test
    @DisplayName("Linear graph even: n=4, path 0-1-2-3 → [1,2]")
    void linearGraphEven() {
        List<Integer> result = solution.findMinHeightTrees(4,
                new int[][]{{0, 1}, {1, 2}, {2, 3}});
        assertEquals(List.of(1, 2), sorted(result));
    }
}
