package grind75.problems.hard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Stack")
@Tag("MonotonicStack")
@DisplayName("LeetCode #84 - Largest Rectangle in Histogram")
class LargestRectangleInHistogramTest {

    private LargestRectangleInHistogram solution;

    @BeforeEach
    void setUp() {
        solution = new LargestRectangleInHistogram();
    }

    @Test
    @DisplayName("Example 1: heights=[2,1,5,6,2,3] -> 10")
    void example1() {
        assertEquals(10, solution.largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}));
    }

    @Test
    @DisplayName("Example 2: heights=[2,4] -> 4")
    void example2() {
        assertEquals(4, solution.largestRectangleArea(new int[]{2, 4}));
    }

    @Test
    @DisplayName("Single bar: heights=[5] -> 5")
    void singleBar() {
        assertEquals(5, solution.largestRectangleArea(new int[]{5}));
    }

    @Test
    @DisplayName("All same height: heights=[3,3,3,3] -> 12")
    void allSameHeight() {
        assertEquals(12, solution.largestRectangleArea(new int[]{3, 3, 3, 3}));
    }

    @Test
    @DisplayName("Ascending: heights=[1,2,3,4,5] -> 9")
    void ascending() {
        assertEquals(9, solution.largestRectangleArea(new int[]{1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("Descending: heights=[5,4,3,2,1] -> 9")
    void descending() {
        assertEquals(9, solution.largestRectangleArea(new int[]{5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("Contains zero: heights=[2,0,2] -> 2")
    void containsZero() {
        assertEquals(2, solution.largestRectangleArea(new int[]{2, 0, 2}));
    }
}
