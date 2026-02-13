package grind75.problems.hard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("TwoPointers")
@Tag("DynamicProgramming")
@Tag("Stack")
@Tag("MonotonicStack")
@DisplayName("LeetCode #42 - Trapping Rain Water")
class TrappingRainWaterTest {

    private TrappingRainWater solution;

    @BeforeEach
    void setUp() {
        solution = new TrappingRainWater();
    }

    @Test
    @DisplayName("Example 1: height=[0,1,0,2,1,0,1,3,2,1,2,1] -> 6")
    void example1() {
        assertEquals(6, solution.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
    }

    @Test
    @DisplayName("Example 2: height=[4,2,0,3,2,5] -> 9")
    void example2() {
        assertEquals(9, solution.trap(new int[]{4, 2, 0, 3, 2, 5}));
    }

    @Test
    @DisplayName("No water: ascending heights [1,2,3,4] -> 0")
    void ascending() {
        assertEquals(0, solution.trap(new int[]{1, 2, 3, 4}));
    }

    @Test
    @DisplayName("No water: descending heights [4,3,2,1] -> 0")
    void descending() {
        assertEquals(0, solution.trap(new int[]{4, 3, 2, 1}));
    }

    @Test
    @DisplayName("Single element: [5] -> 0")
    void singleElement() {
        assertEquals(0, solution.trap(new int[]{5}));
    }

    @Test
    @DisplayName("Two elements: [3,1] -> 0")
    void twoElements() {
        assertEquals(0, solution.trap(new int[]{3, 1}));
    }

    @Test
    @DisplayName("All zeros: [0,0,0,0] -> 0")
    void allZeros() {
        assertEquals(0, solution.trap(new int[]{0, 0, 0, 0}));
    }
}
