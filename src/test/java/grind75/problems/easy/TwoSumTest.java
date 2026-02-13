package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("HashTable")
@DisplayName("LeetCode #1 - Two Sum")
class TwoSumTest {

    private TwoSum solution;

    @BeforeEach
    void setUp() {
        solution = new TwoSum();
    }

    @Test
    @DisplayName("Example 1: nums=[2,7,11,15], target=9 → [0,1]")
    void example1() {
        int[] result = solution.twoSum(new int[]{2, 7, 11, 15}, 9);
        Arrays.sort(result);
        assertArrayEquals(new int[]{0, 1}, result);
    }

    @Test
    @DisplayName("Example 2: nums=[3,2,4], target=6 → [1,2]")
    void example2() {
        int[] result = solution.twoSum(new int[]{3, 2, 4}, 6);
        Arrays.sort(result);
        assertArrayEquals(new int[]{1, 2}, result);
    }

    @Test
    @DisplayName("Example 3: nums=[3,3], target=6 → [0,1]")
    void example3() {
        int[] result = solution.twoSum(new int[]{3, 3}, 6);
        Arrays.sort(result);
        assertArrayEquals(new int[]{0, 1}, result);
    }

    @Test
    @DisplayName("Negative numbers: nums=[-1,-2,-3,-4,-5], target=-8 → [2,4]")
    void negativeNumbers() {
        int[] result = solution.twoSum(new int[]{-1, -2, -3, -4, -5}, -8);
        Arrays.sort(result);
        assertArrayEquals(new int[]{2, 4}, result);
    }

    @Test
    @DisplayName("Large values: nums=[1000000000,2,3,1000000000], target=2000000000 → [0,3]")
    void largeValues() {
        int[] result = solution.twoSum(new int[]{1000000000, 2, 3, 1000000000}, 2000000000);
        Arrays.sort(result);
        assertArrayEquals(new int[]{0, 3}, result);
    }

    @Test
    @DisplayName("Two elements: nums=[1,2], target=3 → [0,1]")
    void twoElements() {
        int[] result = solution.twoSum(new int[]{1, 2}, 3);
        Arrays.sort(result);
        assertArrayEquals(new int[]{0, 1}, result);
    }

    @Test
    @DisplayName("Target with zero: nums=[0,4,3,0], target=0 → [0,3]")
    void targetZero() {
        int[] result = solution.twoSum(new int[]{0, 4, 3, 0}, 0);
        Arrays.sort(result);
        assertArrayEquals(new int[]{0, 3}, result);
    }
}
