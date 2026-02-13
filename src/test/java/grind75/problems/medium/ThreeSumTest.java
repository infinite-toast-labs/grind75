package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("TwoPointers")
@Tag("Sorting")
@DisplayName("LeetCode #15 - 3Sum")
class ThreeSumTest {

    private ThreeSum solution;

    @BeforeEach
    void setUp() {
        solution = new ThreeSum();
    }

    private void assertTripletsMatch(List<List<Integer>> expected, List<List<Integer>> actual) {
        assertEquals(expected.size(), actual.size());
        for (List<Integer> triplet : expected) {
            List<Integer> sorted = triplet.stream().sorted().toList();
            assertTrue(actual.stream().anyMatch(a -> {
                List<Integer> aSorted = a.stream().sorted().toList();
                return aSorted.equals(sorted);
            }), "Expected triplet " + sorted + " not found in " + actual);
        }
    }

    @Test
    @DisplayName("Example 1: nums=[-1,0,1,2,-1,-4] → [[-1,-1,2],[-1,0,1]]")
    void example1() {
        List<List<Integer>> result = solution.threeSum(new int[]{-1, 0, 1, 2, -1, -4});
        assertTripletsMatch(
                List.of(Arrays.asList(-1, -1, 2), Arrays.asList(-1, 0, 1)),
                result
        );
    }

    @Test
    @DisplayName("Example 2: nums=[0,1,1] → []")
    void example2() {
        List<List<Integer>> result = solution.threeSum(new int[]{0, 1, 1});
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Example 3: nums=[0,0,0] → [[0,0,0]]")
    void example3() {
        List<List<Integer>> result = solution.threeSum(new int[]{0, 0, 0});
        assertTripletsMatch(List.of(Arrays.asList(0, 0, 0)), result);
    }

    @Test
    @DisplayName("No triplet possible: nums=[1,2,-2,-1] → []")
    void noTriplet() {
        List<List<Integer>> result = solution.threeSum(new int[]{1, 2, -2, -1});
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Multiple triplets: nums=[-2,0,1,1,2] → [[-2,0,2],[-2,1,1]]")
    void multipleTriplets() {
        List<List<Integer>> result = solution.threeSum(new int[]{-2, 0, 1, 1, 2});
        assertTripletsMatch(
                List.of(Arrays.asList(-2, 0, 2), Arrays.asList(-2, 1, 1)),
                result
        );
    }

    @Test
    @DisplayName("All zeros: nums=[0,0,0,0] → [[0,0,0]]")
    void allZeros() {
        List<List<Integer>> result = solution.threeSum(new int[]{0, 0, 0, 0});
        assertEquals(1, result.size());
        assertTripletsMatch(List.of(Arrays.asList(0, 0, 0)), result);
    }
}
