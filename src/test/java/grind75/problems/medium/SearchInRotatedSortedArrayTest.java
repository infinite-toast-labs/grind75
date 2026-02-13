package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("BinarySearch")
@DisplayName("LeetCode #33 - Search in Rotated Sorted Array")
class SearchInRotatedSortedArrayTest {

    private SearchInRotatedSortedArray solution;

    @BeforeEach
    void setUp() {
        solution = new SearchInRotatedSortedArray();
    }

    @Test
    @DisplayName("Example 1: nums=[4,5,6,7,0,1,2], target=0 → 4")
    void example1() {
        assertEquals(4, solution.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
    }

    @Test
    @DisplayName("Example 2: nums=[4,5,6,7,0,1,2], target=3 → -1")
    void example2() {
        assertEquals(-1, solution.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));
    }

    @Test
    @DisplayName("Example 3: nums=[1], target=0 → -1")
    void example3() {
        assertEquals(-1, solution.search(new int[]{1}, 0));
    }

    @Test
    @DisplayName("Single element found: nums=[1], target=1 → 0")
    void singleElementFound() {
        assertEquals(0, solution.search(new int[]{1}, 1));
    }

    @Test
    @DisplayName("Not rotated: nums=[1,2,3,4,5], target=3 → 2")
    void notRotated() {
        assertEquals(2, solution.search(new int[]{1, 2, 3, 4, 5}, 3));
    }

    @Test
    @DisplayName("Target at beginning: nums=[4,5,6,7,0,1,2], target=4 → 0")
    void targetAtBeginning() {
        assertEquals(0, solution.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 4));
    }

    @Test
    @DisplayName("Target at end: nums=[4,5,6,7,0,1,2], target=2 → 6")
    void targetAtEnd() {
        assertEquals(6, solution.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 2));
    }
}
