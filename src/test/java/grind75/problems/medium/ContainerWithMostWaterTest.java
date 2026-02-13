package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("TwoPointers")
@Tag("Greedy")
@DisplayName("LeetCode #11 - Container With Most Water")
class ContainerWithMostWaterTest {

    private ContainerWithMostWater solution;

    @BeforeEach
    void setUp() {
        solution = new ContainerWithMostWater();
    }

    @Test
    @DisplayName("Example 1: [1,8,6,2,5,4,8,3,7] → 49")
    void example1() {
        assertEquals(49, solution.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
    }

    @Test
    @DisplayName("Example 2: [1,1] → 1")
    void example2() {
        assertEquals(1, solution.maxArea(new int[]{1, 1}));
    }

    @Test
    @DisplayName("Decreasing heights: [5,4,3,2,1] → 6")
    void decreasingHeights() {
        assertEquals(6, solution.maxArea(new int[]{5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("Increasing heights: [1,2,3,4,5] → 6")
    void increasingHeights() {
        assertEquals(6, solution.maxArea(new int[]{1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("All same height: [3,3,3,3] → 9")
    void allSameHeight() {
        assertEquals(9, solution.maxArea(new int[]{3, 3, 3, 3}));
    }

    @Test
    @DisplayName("One zero height: [0,5] → 0")
    void oneZero() {
        assertEquals(0, solution.maxArea(new int[]{0, 5}));
    }

    @Test
    @DisplayName("Tallest at ends: [10,1,1,1,10] → 40")
    void tallestAtEnds() {
        assertEquals(40, solution.maxArea(new int[]{10, 1, 1, 1, 10}));
    }
}
