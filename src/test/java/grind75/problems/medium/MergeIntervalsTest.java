package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Sorting")
@DisplayName("LeetCode #56 - Merge Intervals")
class MergeIntervalsTest {

    private MergeIntervals solution;

    @BeforeEach
    void setUp() {
        solution = new MergeIntervals();
    }

    @Test
    @DisplayName("Example 1: intervals=[[1,3],[2,6],[8,10],[15,18]] → [[1,6],[8,10],[15,18]]")
    void example1() {
        int[][] result = solution.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}});
        assertArrayEquals(new int[][]{{1, 6}, {8, 10}, {15, 18}}, result);
    }

    @Test
    @DisplayName("Example 2: intervals=[[1,4],[4,5]] → [[1,5]]")
    void example2() {
        int[][] result = solution.merge(new int[][]{{1, 4}, {4, 5}});
        assertArrayEquals(new int[][]{{1, 5}}, result);
    }

    @Test
    @DisplayName("No overlap: intervals=[[1,2],[3,4],[5,6]] → [[1,2],[3,4],[5,6]]")
    void noOverlap() {
        int[][] result = solution.merge(new int[][]{{1, 2}, {3, 4}, {5, 6}});
        assertArrayEquals(new int[][]{{1, 2}, {3, 4}, {5, 6}}, result);
    }

    @Test
    @DisplayName("All merge: intervals=[[1,4],[2,5],[3,6]] → [[1,6]]")
    void allMerge() {
        int[][] result = solution.merge(new int[][]{{1, 4}, {2, 5}, {3, 6}});
        assertArrayEquals(new int[][]{{1, 6}}, result);
    }

    @Test
    @DisplayName("Single interval: intervals=[[1,5]] → [[1,5]]")
    void singleInterval() {
        int[][] result = solution.merge(new int[][]{{1, 5}});
        assertArrayEquals(new int[][]{{1, 5}}, result);
    }

    @Test
    @DisplayName("Contained interval: intervals=[[1,10],[2,5],[3,7]] → [[1,10]]")
    void containedInterval() {
        int[][] result = solution.merge(new int[][]{{1, 10}, {2, 5}, {3, 7}});
        assertArrayEquals(new int[][]{{1, 10}}, result);
    }

    @Test
    @DisplayName("Unsorted input: intervals=[[3,4],[1,2],[5,6]] → [[1,2],[3,4],[5,6]]")
    void unsortedInput() {
        int[][] result = solution.merge(new int[][]{{3, 4}, {1, 2}, {5, 6}});
        assertArrayEquals(new int[][]{{1, 2}, {3, 4}, {5, 6}}, result);
    }
}
