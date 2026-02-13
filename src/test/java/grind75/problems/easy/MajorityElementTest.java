package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("HashTable")
@Tag("Sorting")
@DisplayName("LeetCode #169 - Majority Element")
class MajorityElementTest {

    private MajorityElement solution;

    @BeforeEach
    void setUp() {
        solution = new MajorityElement();
    }

    @Test
    @DisplayName("Example 1: nums=[3,2,3] → 3")
    void example1() {
        assertEquals(3, solution.majorityElement(new int[]{3, 2, 3}));
    }

    @Test
    @DisplayName("Example 2: nums=[2,2,1,1,1,2,2] → 2")
    void example2() {
        assertEquals(2, solution.majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}));
    }

    @Test
    @DisplayName("Single element: nums=[1] → 1")
    void singleElement() {
        assertEquals(1, solution.majorityElement(new int[]{1}));
    }

    @Test
    @DisplayName("All same: nums=[5,5,5] → 5")
    void allSame() {
        assertEquals(5, solution.majorityElement(new int[]{5, 5, 5}));
    }

    @Test
    @DisplayName("Negative majority: nums=[-1,-1,2] → -1")
    void negativeMajority() {
        assertEquals(-1, solution.majorityElement(new int[]{-1, -1, 2}));
    }

    @Test
    @DisplayName("Two elements: nums=[1,1] → 1")
    void twoElements() {
        assertEquals(1, solution.majorityElement(new int[]{1, 1}));
    }

    @Test
    @DisplayName("Majority at end: nums=[1,2,2,2] → 2")
    void majorityAtEnd() {
        assertEquals(2, solution.majorityElement(new int[]{1, 2, 2, 2}));
    }
}
