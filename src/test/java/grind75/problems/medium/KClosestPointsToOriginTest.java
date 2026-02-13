package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Math")
@Tag("Sorting")
@Tag("Heap")
@DisplayName("LeetCode #973 - K Closest Points to Origin")
class KClosestPointsToOriginTest {

    private KClosestPointsToOrigin solution;

    @BeforeEach
    void setUp() {
        solution = new KClosestPointsToOrigin();
    }

    private void assertPointsMatch(int[][] expected, int[][] actual) {
        assertEquals(expected.length, actual.length);
        Arrays.sort(expected, Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));
        Arrays.sort(actual, Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));
        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 1: points=[[1,3],[-2,2]], k=1 → [[-2,2]]")
    void example1() {
        int[][] result = solution.kClosest(new int[][]{{1, 3}, {-2, 2}}, 1);
        assertPointsMatch(new int[][]{{-2, 2}}, result);
    }

    @Test
    @DisplayName("Example 2: points=[[3,3],[5,-1],[-2,4]], k=2 → [[3,3],[-2,4]]")
    void example2() {
        int[][] result = solution.kClosest(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2);
        assertPointsMatch(new int[][]{{3, 3}, {-2, 4}}, result);
    }

    @Test
    @DisplayName("Single point: points=[[1,1]], k=1 → [[1,1]]")
    void singlePoint() {
        int[][] result = solution.kClosest(new int[][]{{1, 1}}, 1);
        assertPointsMatch(new int[][]{{1, 1}}, result);
    }

    @Test
    @DisplayName("Origin point: points=[[0,0],[1,1]], k=1 → [[0,0]]")
    void originPoint() {
        int[][] result = solution.kClosest(new int[][]{{0, 0}, {1, 1}}, 1);
        assertPointsMatch(new int[][]{{0, 0}}, result);
    }

    @Test
    @DisplayName("All points returned: points=[[1,1],[2,2],[3,3]], k=3 → [[1,1],[2,2],[3,3]]")
    void allPoints() {
        int[][] result = solution.kClosest(new int[][]{{1, 1}, {2, 2}, {3, 3}}, 3);
        assertPointsMatch(new int[][]{{1, 1}, {2, 2}, {3, 3}}, result);
    }

    @Test
    @DisplayName("Negative coordinates: points=[[-1,-1],[-2,-2],[3,3]], k=2 → [[-1,-1],[-2,-2]]")
    void negativeCoordinates() {
        int[][] result = solution.kClosest(new int[][]{{-1, -1}, {-2, -2}, {3, 3}}, 2);
        assertPointsMatch(new int[][]{{-1, -1}, {-2, -2}}, result);
    }
}
