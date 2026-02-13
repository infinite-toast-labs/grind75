package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Backtracking")
@Tag("BitManipulation")
@DisplayName("LeetCode #78 - Subsets")
class SubsetsTest {

    private Subsets solution;

    @BeforeEach
    void setUp() {
        solution = new Subsets();
    }

    private List<List<Integer>> normalize(List<List<Integer>> lists) {
        List<List<Integer>> result = new ArrayList<>();
        for (List<Integer> list : lists) {
            List<Integer> copy = new ArrayList<>(list);
            Collections.sort(copy);
            result.add(copy);
        }
        result.sort((a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                int cmp = Integer.compare(a.get(i), b.get(i));
                if (cmp != 0) return cmp;
            }
            return Integer.compare(a.size(), b.size());
        });
        return result;
    }

    @Test
    @DisplayName("Example 1: [1,2,3] → 8 subsets")
    void example1() {
        List<List<Integer>> expected = List.of(
                List.of(), List.of(1), List.of(2), List.of(1, 2),
                List.of(3), List.of(1, 3), List.of(2, 3), List.of(1, 2, 3)
        );
        List<List<Integer>> result = solution.subsets(new int[]{1, 2, 3});
        assertEquals(normalize(expected), normalize(result));
    }

    @Test
    @DisplayName("Example 2: [0] → [[],[0]]")
    void example2() {
        List<List<Integer>> expected = List.of(List.of(), List.of(0));
        List<List<Integer>> result = solution.subsets(new int[]{0});
        assertEquals(normalize(expected), normalize(result));
    }

    @Test
    @DisplayName("Two elements: [1,2] → 4 subsets")
    void twoElements() {
        List<List<Integer>> expected = List.of(
                List.of(), List.of(1), List.of(2), List.of(1, 2)
        );
        List<List<Integer>> result = solution.subsets(new int[]{1, 2});
        assertEquals(normalize(expected), normalize(result));
    }

    @Test
    @DisplayName("Negative numbers: [-1,0,1] → 8 subsets")
    void negativeNumbers() {
        List<List<Integer>> result = solution.subsets(new int[]{-1, 0, 1});
        assertEquals(8, result.size());
    }

    @Test
    @DisplayName("Result always contains empty set")
    void containsEmptySet() {
        List<List<Integer>> result = solution.subsets(new int[]{1, 2, 3});
        assertTrue(result.stream().anyMatch(List::isEmpty));
    }

    @Test
    @DisplayName("Result size is 2^n")
    void correctSize() {
        int[] nums = {1, 2, 3, 4};
        List<List<Integer>> result = solution.subsets(nums);
        assertEquals(16, result.size());
    }
}
