package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("DynamicProgramming")
@Tag("DivideAndConquer")
@DisplayName("LeetCode #53 - Maximum Subarray")
class MaximumSubarrayTest {

    private MaximumSubarray solution;

    @BeforeEach
    void setUp() {
        solution = new MaximumSubarray();
    }

    @Test
    @DisplayName("Example 1: nums=[-2,1,-3,4,-1,2,1,-5,4] → 6")
    void example1() {
        assertEquals(6, solution.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }

    @Test
    @DisplayName("Example 2: nums=[1] → 1")
    void example2() {
        assertEquals(1, solution.maxSubArray(new int[]{1}));
    }

    @Test
    @DisplayName("Example 3: nums=[5,4,-1,7,8] → 23")
    void example3() {
        assertEquals(23, solution.maxSubArray(new int[]{5, 4, -1, 7, 8}));
    }

    @Test
    @DisplayName("All negative: nums=[-3,-2,-1,-4] → -1")
    void allNegative() {
        assertEquals(-1, solution.maxSubArray(new int[]{-3, -2, -1, -4}));
    }

    @Test
    @DisplayName("All positive: nums=[1,2,3,4] → 10")
    void allPositive() {
        assertEquals(10, solution.maxSubArray(new int[]{1, 2, 3, 4}));
    }

    @Test
    @DisplayName("Single negative element: nums=[-1] → -1")
    void singleNegative() {
        assertEquals(-1, solution.maxSubArray(new int[]{-1}));
    }

    @Test
    @DisplayName("Mixed with zero: nums=[-2,0,-1] → 0")
    void mixedWithZero() {
        assertEquals(0, solution.maxSubArray(new int[]{-2, 0, -1}));
    }
}
