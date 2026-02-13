package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Backtracking")
@DisplayName("LeetCode #39 - Combination Sum")
class CombinationSumTest {

    private CombinationSum solution;

    @BeforeEach
    void setUp() {
        solution = new CombinationSum();
    }

    private void assertCombinationsMatch(List<List<Integer>> expected, List<List<Integer>> actual) {
        assertEquals(expected.size(), actual.size(), "Number of combinations should match");
        for (List<Integer> combo : expected) {
            List<Integer> sorted = combo.stream().sorted().toList();
            assertTrue(actual.stream().anyMatch(a -> {
                List<Integer> aSorted = a.stream().sorted().toList();
                return aSorted.equals(sorted);
            }), "Expected combination " + sorted + " not found in " + actual);
        }
    }

    @Test
    @DisplayName("Example 1: candidates=[2,3,6,7], target=7 → [[2,2,3],[7]]")
    void example1() {
        List<List<Integer>> result = solution.combinationSum(new int[]{2, 3, 6, 7}, 7);
        assertCombinationsMatch(
                List.of(Arrays.asList(2, 2, 3), List.of(7)),
                result
        );
    }

    @Test
    @DisplayName("Example 2: candidates=[2,3,5], target=8 → [[2,2,2,2],[2,3,3],[3,5]]")
    void example2() {
        List<List<Integer>> result = solution.combinationSum(new int[]{2, 3, 5}, 8);
        assertCombinationsMatch(
                List.of(Arrays.asList(2, 2, 2, 2), Arrays.asList(2, 3, 3), Arrays.asList(3, 5)),
                result
        );
    }

    @Test
    @DisplayName("Example 3: candidates=[2], target=1 → []")
    void example3() {
        List<List<Integer>> result = solution.combinationSum(new int[]{2}, 1);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Single candidate exact match: candidates=[3], target=3 → [[3]]")
    void singleCandidateExact() {
        List<List<Integer>> result = solution.combinationSum(new int[]{3}, 3);
        assertCombinationsMatch(List.of(List.of(3)), result);
    }

    @Test
    @DisplayName("Single candidate repeated: candidates=[2], target=6 → [[2,2,2]]")
    void singleCandidateRepeated() {
        List<List<Integer>> result = solution.combinationSum(new int[]{2}, 6);
        assertCombinationsMatch(List.of(Arrays.asList(2, 2, 2)), result);
    }

    @Test
    @DisplayName("Multiple ways: candidates=[1,2], target=3 → [[1,1,1],[1,2]]")
    void multipleWays() {
        List<List<Integer>> result = solution.combinationSum(new int[]{1, 2}, 3);
        assertCombinationsMatch(
                List.of(Arrays.asList(1, 1, 1), Arrays.asList(1, 2)),
                result
        );
    }
}
