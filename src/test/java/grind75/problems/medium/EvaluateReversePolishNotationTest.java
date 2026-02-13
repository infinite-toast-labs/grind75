package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Math")
@Tag("Stack")
@DisplayName("LeetCode #150 - Evaluate Reverse Polish Notation")
class EvaluateReversePolishNotationTest {

    private EvaluateReversePolishNotation solution;

    @BeforeEach
    void setUp() {
        solution = new EvaluateReversePolishNotation();
    }

    @Test
    @DisplayName("Example 1: tokens=[\"2\",\"1\",\"+\",\"3\",\"*\"] → 9")
    void example1() {
        assertEquals(9, solution.evalRPN(new String[]{"2", "1", "+", "3", "*"}));
    }

    @Test
    @DisplayName("Example 2: tokens=[\"4\",\"13\",\"5\",\"/\",\"+\"] → 6")
    void example2() {
        assertEquals(6, solution.evalRPN(new String[]{"4", "13", "5", "/", "+"}));
    }

    @Test
    @DisplayName("Example 3: tokens=[\"10\",\"6\",\"9\",\"3\",\"+\",\"-11\",\"*\",\"/\",\"*\",\"17\",\"+\",\"5\",\"+\"] → 22")
    void example3() {
        assertEquals(22, solution.evalRPN(new String[]{
                "10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"
        }));
    }

    @Test
    @DisplayName("Single number: tokens=[\"42\"] → 42")
    void singleNumber() {
        assertEquals(42, solution.evalRPN(new String[]{"42"}));
    }

    @Test
    @DisplayName("Subtraction: tokens=[\"5\",\"3\",\"-\"] → 2")
    void subtraction() {
        assertEquals(2, solution.evalRPN(new String[]{"5", "3", "-"}));
    }

    @Test
    @DisplayName("Division truncates toward zero: tokens=[\"7\",\"-2\",\"/\"] → -3")
    void divisionTruncation() {
        assertEquals(-3, solution.evalRPN(new String[]{"7", "-2", "/"}));
    }

    @Test
    @DisplayName("Negative numbers: tokens=[\"-1\",\"-2\",\"*\"] → 2")
    void negativeNumbers() {
        assertEquals(2, solution.evalRPN(new String[]{"-1", "-2", "*"}));
    }
}
