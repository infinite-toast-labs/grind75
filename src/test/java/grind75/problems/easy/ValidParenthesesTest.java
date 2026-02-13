package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("Stack")
@DisplayName("LeetCode #20 - Valid Parentheses")
class ValidParenthesesTest {

    private ValidParentheses solution;

    @BeforeEach
    void setUp() {
        solution = new ValidParentheses();
    }

    @Test
    @DisplayName("Example 1: s=\"()\" -> true")
    void example1() {
        assertTrue(solution.isValid("()"));
    }

    @Test
    @DisplayName("Example 2: s=\"()[]{}\" -> true")
    void example2() {
        assertTrue(solution.isValid("()[]{}"));
    }

    @Test
    @DisplayName("Example 3: s=\"(]\" -> false")
    void example3() {
        assertFalse(solution.isValid("(]"));
    }

    @Test
    @DisplayName("Example 4: s=\"([])\" -> true")
    void example4() {
        assertTrue(solution.isValid("([])"));
    }

    @Test
    @DisplayName("Single opening bracket: s=\"(\" -> false")
    void singleOpeningBracket() {
        assertFalse(solution.isValid("("));
    }

    @Test
    @DisplayName("Single closing bracket: s=\")\" -> false")
    void singleClosingBracket() {
        assertFalse(solution.isValid(")"));
    }

    @Test
    @DisplayName("Nested brackets: s=\"{[()]}\" -> true")
    void nestedBrackets() {
        assertTrue(solution.isValid("{[()]}"));
    }
}
