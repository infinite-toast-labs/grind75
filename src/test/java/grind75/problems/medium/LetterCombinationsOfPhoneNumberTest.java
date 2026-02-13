package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("HashTable")
@Tag("Backtracking")
@DisplayName("LeetCode #17 - Letter Combinations of a Phone Number")
class LetterCombinationsOfPhoneNumberTest {

    private LetterCombinationsOfPhoneNumber solution;

    @BeforeEach
    void setUp() {
        solution = new LetterCombinationsOfPhoneNumber();
    }

    private List<String> sorted(List<String> list) {
        List<String> copy = new ArrayList<>(list);
        Collections.sort(copy);
        return copy;
    }

    @Test
    @DisplayName("Example 1: \"23\" → [ad,ae,af,bd,be,bf,cd,ce,cf]")
    void example1() {
        List<String> expected = List.of("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf");
        List<String> result = solution.letterCombinations("23");
        assertEquals(sorted(expected), sorted(result));
    }

    @Test
    @DisplayName("Example 2: \"\" → []")
    void example2() {
        assertEquals(List.of(), solution.letterCombinations(""));
    }

    @Test
    @DisplayName("Example 3: \"2\" → [a,b,c]")
    void example3() {
        List<String> expected = List.of("a", "b", "c");
        List<String> result = solution.letterCombinations("2");
        assertEquals(sorted(expected), sorted(result));
    }

    @Test
    @DisplayName("Digit 7 has four letters: \"7\" → [p,q,r,s]")
    void digitSeven() {
        List<String> expected = List.of("p", "q", "r", "s");
        List<String> result = solution.letterCombinations("7");
        assertEquals(sorted(expected), sorted(result));
    }

    @Test
    @DisplayName("Digit 9 has four letters: \"9\" → [w,x,y,z]")
    void digitNine() {
        List<String> expected = List.of("w", "x", "y", "z");
        List<String> result = solution.letterCombinations("9");
        assertEquals(sorted(expected), sorted(result));
    }

    @Test
    @DisplayName("Three digits: \"234\" → 27 combinations")
    void threeDigits() {
        List<String> result = solution.letterCombinations("234");
        assertEquals(27, result.size());
    }

    @Test
    @DisplayName("Four digits with 7 and 9: \"7979\" → 256 combinations")
    void fourDigitsWithSevenAndNine() {
        List<String> result = solution.letterCombinations("7979");
        assertEquals(256, result.size());
    }
}
