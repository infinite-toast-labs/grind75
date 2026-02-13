package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("PrefixSum")
@DisplayName("LeetCode #238 - Product of Array Except Self")
class ProductOfArrayExceptSelfTest {

    private ProductOfArrayExceptSelf solution;

    @BeforeEach
    void setUp() {
        solution = new ProductOfArrayExceptSelf();
    }

    @Test
    @DisplayName("Example 1: nums=[1,2,3,4] → [24,12,8,6]")
    void example1() {
        assertArrayEquals(new int[]{24, 12, 8, 6},
                solution.productExceptSelf(new int[]{1, 2, 3, 4}));
    }

    @Test
    @DisplayName("Example 2: nums=[-1,1,0,-3,3] → [0,0,9,0,0]")
    void example2() {
        assertArrayEquals(new int[]{0, 0, 9, 0, 0},
                solution.productExceptSelf(new int[]{-1, 1, 0, -3, 3}));
    }

    @Test
    @DisplayName("Two elements: nums=[2,3] → [3,2]")
    void twoElements() {
        assertArrayEquals(new int[]{3, 2},
                solution.productExceptSelf(new int[]{2, 3}));
    }

    @Test
    @DisplayName("Contains multiple zeros: nums=[0,0,1] → [0,0,0]")
    void multipleZeros() {
        assertArrayEquals(new int[]{0, 0, 0},
                solution.productExceptSelf(new int[]{0, 0, 1}));
    }

    @Test
    @DisplayName("All ones: nums=[1,1,1,1] → [1,1,1,1]")
    void allOnes() {
        assertArrayEquals(new int[]{1, 1, 1, 1},
                solution.productExceptSelf(new int[]{1, 1, 1, 1}));
    }

    @Test
    @DisplayName("Negative numbers: nums=[-1,-2,-3,-4] → [-24,-12,-8,-6]")
    void negativeNumbers() {
        assertArrayEquals(new int[]{-24, -12, -8, -6},
                solution.productExceptSelf(new int[]{-1, -2, -3, -4}));
    }
}
