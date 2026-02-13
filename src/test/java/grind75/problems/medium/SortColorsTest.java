package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("TwoPointers")
@Tag("Sorting")
@DisplayName("LeetCode #75 - Sort Colors")
class SortColorsTest {

    private SortColors solution;

    @BeforeEach
    void setUp() {
        solution = new SortColors();
    }

    @Test
    @DisplayName("Example 1: [2,0,2,1,1,0] → [0,0,1,1,2,2]")
    void example1() {
        int[] nums = {2, 0, 2, 1, 1, 0};
        solution.sortColors(nums);
        assertArrayEquals(new int[]{0, 0, 1, 1, 2, 2}, nums);
    }

    @Test
    @DisplayName("Example 2: [2,0,1] → [0,1,2]")
    void example2() {
        int[] nums = {2, 0, 1};
        solution.sortColors(nums);
        assertArrayEquals(new int[]{0, 1, 2}, nums);
    }

    @Test
    @DisplayName("Already sorted: [0,0,1,1,2,2] → [0,0,1,1,2,2]")
    void alreadySorted() {
        int[] nums = {0, 0, 1, 1, 2, 2};
        solution.sortColors(nums);
        assertArrayEquals(new int[]{0, 0, 1, 1, 2, 2}, nums);
    }

    @Test
    @DisplayName("Reverse sorted: [2,2,1,1,0,0] → [0,0,1,1,2,2]")
    void reverseSorted() {
        int[] nums = {2, 2, 1, 1, 0, 0};
        solution.sortColors(nums);
        assertArrayEquals(new int[]{0, 0, 1, 1, 2, 2}, nums);
    }

    @Test
    @DisplayName("Single element: [1] → [1]")
    void singleElement() {
        int[] nums = {1};
        solution.sortColors(nums);
        assertArrayEquals(new int[]{1}, nums);
    }

    @Test
    @DisplayName("All same color: [2,2,2] → [2,2,2]")
    void allSameColor() {
        int[] nums = {2, 2, 2};
        solution.sortColors(nums);
        assertArrayEquals(new int[]{2, 2, 2}, nums);
    }

    @Test
    @DisplayName("Only two colors: [1,0,1,0] → [0,0,1,1]")
    void twoColors() {
        int[] nums = {1, 0, 1, 0};
        solution.sortColors(nums);
        assertArrayEquals(new int[]{0, 0, 1, 1}, nums);
    }
}
