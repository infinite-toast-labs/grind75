package grind75.problems.hard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("Math")
@Tag("Stack")
@Tag("Recursion")
@DisplayName("LeetCode #224 - Basic Calculator")
class BasicCalculatorTest {

    private BasicCalculator solution;

    @BeforeEach
    void setUp() {
        solution = new BasicCalculator();
    }

    @Test
    @DisplayName("Example 1: \"1 + 1\" -> 2")
    void example1() {
        assertEquals(2, solution.calculate("1 + 1"));
    }

    @Test
    @DisplayName("Example 2: \" 2-1 + 2 \" -> 3")
    void example2() {
        assertEquals(3, solution.calculate(" 2-1 + 2 "));
    }

    @Test
    @DisplayName("Example 3: \"(1+(4+5+2)-3)+(6+8)\" -> 23")
    void example3() {
        assertEquals(23, solution.calculate("(1+(4+5+2)-3)+(6+8)"));
    }

    @Test
    @DisplayName("Single number: \"42\" -> 42")
    void singleNumber() {
        assertEquals(42, solution.calculate("42"));
    }

    @Test
    @DisplayName("Unary minus: \"-2+ 1\" -> -1")
    void unaryMinus() {
        assertEquals(-1, solution.calculate("-2+ 1"));
    }

    @Test
    @DisplayName("Nested parentheses: \"1-(     -2)\" -> 3")
    void nestedParentheses() {
        assertEquals(3, solution.calculate("1-(     -2)"));
    }

    @Test
    @DisplayName("Complex expression: \"- (3 + (4 + 5))\" -> -12")
    void complexExpression() {
        assertEquals(-12, solution.calculate("- (3 + (4 + 5))"));
    }
}
