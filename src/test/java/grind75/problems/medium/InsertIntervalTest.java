package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@DisplayName("LeetCode #57 - Insert Interval")
class InsertIntervalTest {

    private InsertInterval solution;

    @BeforeEach
    void setUp() {
        solution = new InsertInterval();
    }

    @Test
    @DisplayName("Example 1: intervals=[[1,3],[6,9]], newInterval=[2,5] → [[1,5],[6,9]]")
    void example1() {
        int[][] result = solution.insert(
                new int[][]{{1, 3}, {6, 9}},
                new int[]{2, 5}
        );
        assertArrayEquals(new int[][]{{1, 5}, {6, 9}}, result);
    }

    @Test
    @DisplayName("Example 2: intervals=[[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval=[4,8] → [[1,2],[3,10],[12,16]]")
    void example2() {
        int[][] result = solution.insert(
                new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}},
                new int[]{4, 8}
        );
        assertArrayEquals(new int[][]{{1, 2}, {3, 10}, {12, 16}}, result);
    }

    @Test
    @DisplayName("Empty intervals: intervals=[], newInterval=[5,7] → [[5,7]]")
    void emptyIntervals() {
        int[][] result = solution.insert(new int[][]{}, new int[]{5, 7});
        assertArrayEquals(new int[][]{{5, 7}}, result);
    }

    @Test
    @DisplayName("No overlap, insert at beginning: intervals=[[3,5],[6,9]], newInterval=[1,2] → [[1,2],[3,5],[6,9]]")
    void insertAtBeginning() {
        int[][] result = solution.insert(
                new int[][]{{3, 5}, {6, 9}},
                new int[]{1, 2}
        );
        assertArrayEquals(new int[][]{{1, 2}, {3, 5}, {6, 9}}, result);
    }

    @Test
    @DisplayName("No overlap, insert at end: intervals=[[1,2],[3,5]], newInterval=[6,8] → [[1,2],[3,5],[6,8]]")
    void insertAtEnd() {
        int[][] result = solution.insert(
                new int[][]{{1, 2}, {3, 5}},
                new int[]{6, 8}
        );
        assertArrayEquals(new int[][]{{1, 2}, {3, 5}, {6, 8}}, result);
    }

    @Test
    @DisplayName("Merge all: intervals=[[1,3],[4,6],[7,9]], newInterval=[1,9] → [[1,9]]")
    void mergeAll() {
        int[][] result = solution.insert(
                new int[][]{{1, 3}, {4, 6}, {7, 9}},
                new int[]{1, 9}
        );
        assertArrayEquals(new int[][]{{1, 9}}, result);
    }

    @Test
    @DisplayName("Contained interval: intervals=[[1,5]], newInterval=[2,3] → [[1,5]]")
    void containedInterval() {
        int[][] result = solution.insert(
                new int[][]{{1, 5}},
                new int[]{2, 3}
        );
        assertArrayEquals(new int[][]{{1, 5}}, result);
    }
}
