package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("BinarySearch")
@DisplayName("LeetCode #704 - Binary Search")
class BinarySearchProblemTest {

    private BinarySearchProblem solution;

    @BeforeEach
    void setUp() {
        solution = new BinarySearchProblem();
    }

    @Test
    @DisplayName("Example 1: nums=[-1,0,3,5,9,12], target=9 -> 4")
    void example1() {
        assertEquals(4, solution.search(new int[]{-1, 0, 3, 5, 9, 12}, 9));
    }

    @Test
    @DisplayName("Example 2: nums=[-1,0,3,5,9,12], target=2 -> -1")
    void example2() {
        assertEquals(-1, solution.search(new int[]{-1, 0, 3, 5, 9, 12}, 2));
    }

    @Test
    @DisplayName("Single element found: nums=[5], target=5 -> 0")
    void singleElementFound() {
        assertEquals(0, solution.search(new int[]{5}, 5));
    }

    @Test
    @DisplayName("Single element not found: nums=[5], target=3 -> -1")
    void singleElementNotFound() {
        assertEquals(-1, solution.search(new int[]{5}, 3));
    }

    @Test
    @DisplayName("Target at first position: nums=[1,2,3,4,5], target=1 -> 0")
    void targetAtFirst() {
        assertEquals(0, solution.search(new int[]{1, 2, 3, 4, 5}, 1));
    }

    @Test
    @DisplayName("Target at last position: nums=[1,2,3,4,5], target=5 -> 4")
    void targetAtLast() {
        assertEquals(4, solution.search(new int[]{1, 2, 3, 4, 5}, 5));
    }

    @Test
    @DisplayName("Negative numbers: nums=[-10,-5,-2,0,3], target=-5 -> 1")
    void negativeNumbers() {
        assertEquals(1, solution.search(new int[]{-10, -5, -2, 0, 3}, -5));
    }
}
