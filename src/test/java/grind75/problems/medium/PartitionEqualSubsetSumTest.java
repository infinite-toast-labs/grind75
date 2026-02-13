package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("DynamicProgramming")
@DisplayName("LeetCode #416 - Partition Equal Subset Sum")
class PartitionEqualSubsetSumTest {

    private PartitionEqualSubsetSum solution;

    @BeforeEach
    void setUp() {
        solution = new PartitionEqualSubsetSum();
    }

    @Test
    @DisplayName("Example 1: [1,5,11,5] → true")
    void example1() {
        assertTrue(solution.canPartition(new int[]{1, 5, 11, 5}));
    }

    @Test
    @DisplayName("Example 2: [1,2,3,5] → false")
    void example2() {
        assertFalse(solution.canPartition(new int[]{1, 2, 3, 5}));
    }

    @Test
    @DisplayName("Single element: [1] → false")
    void singleElement() {
        assertFalse(solution.canPartition(new int[]{1}));
    }

    @Test
    @DisplayName("Two equal elements: [3,3] → true")
    void twoEqual() {
        assertTrue(solution.canPartition(new int[]{3, 3}));
    }

    @Test
    @DisplayName("Odd total sum: [1,2,4] → false")
    void oddSum() {
        assertFalse(solution.canPartition(new int[]{1, 2, 4}));
    }

    @Test
    @DisplayName("Multiple elements partition: [1,2,3,4,5,5] → true")
    void multipleElements() {
        assertTrue(solution.canPartition(new int[]{1, 2, 3, 4, 5, 5}));
    }

    @Test
    @DisplayName("All ones even count: [1,1,1,1] → true")
    void allOnesEven() {
        assertTrue(solution.canPartition(new int[]{1, 1, 1, 1}));
    }
}
