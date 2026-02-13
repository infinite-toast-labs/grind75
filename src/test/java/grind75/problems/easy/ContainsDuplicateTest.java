package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("HashTable")
@Tag("Sorting")
@DisplayName("LeetCode #217 - Contains Duplicate")
class ContainsDuplicateTest {

    private ContainsDuplicate solution;

    @BeforeEach
    void setUp() {
        solution = new ContainsDuplicate();
    }

    @Test
    @DisplayName("Example 1: nums=[1,2,3,1] → true")
    void example1() {
        assertTrue(solution.containsDuplicate(new int[]{1, 2, 3, 1}));
    }

    @Test
    @DisplayName("Example 2: nums=[1,2,3,4] → false")
    void example2() {
        assertFalse(solution.containsDuplicate(new int[]{1, 2, 3, 4}));
    }

    @Test
    @DisplayName("Example 3: nums=[1,1,1,3,3,4,3,2,4,2] → true")
    void example3() {
        assertTrue(solution.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}));
    }

    @Test
    @DisplayName("Single element: nums=[1] → false")
    void singleElement() {
        assertFalse(solution.containsDuplicate(new int[]{1}));
    }

    @Test
    @DisplayName("Two same elements: nums=[1,1] → true")
    void twoSameElements() {
        assertTrue(solution.containsDuplicate(new int[]{1, 1}));
    }

    @Test
    @DisplayName("Negative numbers: nums=[-1,-2,-3,-1] → true")
    void negativeNumbers() {
        assertTrue(solution.containsDuplicate(new int[]{-1, -2, -3, -1}));
    }

    @Test
    @DisplayName("All distinct negatives: nums=[-1,-2,-3] → false")
    void allDistinctNegatives() {
        assertFalse(solution.containsDuplicate(new int[]{-1, -2, -3}));
    }
}
