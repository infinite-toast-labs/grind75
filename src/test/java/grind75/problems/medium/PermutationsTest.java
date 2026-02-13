package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Backtracking")
@DisplayName("LeetCode #46 - Permutations")
class PermutationsTest {

    private Permutations solution;

    @BeforeEach
    void setUp() {
        solution = new Permutations();
    }

    @Test
    @DisplayName("Example 1: nums=[1,2,3] → 6 permutations")
    void example1() {
        List<List<Integer>> result = solution.permute(new int[]{1, 2, 3});
        assertEquals(6, result.size());
        Set<List<Integer>> expected = Set.of(
                List.of(1, 2, 3), List.of(1, 3, 2),
                List.of(2, 1, 3), List.of(2, 3, 1),
                List.of(3, 1, 2), List.of(3, 2, 1)
        );
        assertEquals(expected, new HashSet<>(result));
    }

    @Test
    @DisplayName("Example 2: nums=[0,1] → [[0,1],[1,0]]")
    void example2() {
        List<List<Integer>> result = solution.permute(new int[]{0, 1});
        assertEquals(2, result.size());
        Set<List<Integer>> expected = Set.of(List.of(0, 1), List.of(1, 0));
        assertEquals(expected, new HashSet<>(result));
    }

    @Test
    @DisplayName("Example 3: nums=[1] → [[1]]")
    void example3() {
        List<List<Integer>> result = solution.permute(new int[]{1});
        assertEquals(1, result.size());
        assertEquals(List.of(List.of(1)), result);
    }

    @Test
    @DisplayName("Negative numbers: nums=[-1,0,1] → 6 permutations")
    void negativeNumbers() {
        List<List<Integer>> result = solution.permute(new int[]{-1, 0, 1});
        assertEquals(6, result.size());
    }

    @Test
    @DisplayName("No duplicates in result: nums=[1,2,3] → all unique permutations")
    void noDuplicates() {
        List<List<Integer>> result = solution.permute(new int[]{1, 2, 3});
        Set<List<Integer>> unique = new HashSet<>(result);
        assertEquals(result.size(), unique.size());
    }

    @Test
    @DisplayName("Four elements: nums=[1,2,3,4] → 24 permutations")
    void fourElements() {
        List<List<Integer>> result = solution.permute(new int[]{1, 2, 3, 4});
        assertEquals(24, result.size());
    }
}
