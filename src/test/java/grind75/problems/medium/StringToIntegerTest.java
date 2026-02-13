package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@DisplayName("LeetCode #8 - String to Integer (atoi)")
class StringToIntegerTest {

    private StringToInteger solution;

    @BeforeEach
    void setUp() {
        solution = new StringToInteger();
    }

    @Test
    @DisplayName("Example 1: \"42\" → 42")
    void example1() {
        assertEquals(42, solution.myAtoi("42"));
    }

    @Test
    @DisplayName("Example 2: \"   -042\" → -42")
    void example2() {
        assertEquals(-42, solution.myAtoi("   -042"));
    }

    @Test
    @DisplayName("Example 3: \"1337c0d3\" → 1337")
    void example3() {
        assertEquals(1337, solution.myAtoi("1337c0d3"));
    }

    @Test
    @DisplayName("Example 4: \"0-1\" → 0")
    void example4() {
        assertEquals(0, solution.myAtoi("0-1"));
    }

    @Test
    @DisplayName("Example 5: \"words and 987\" → 0")
    void example5() {
        assertEquals(0, solution.myAtoi("words and 987"));
    }

    @Test
    @DisplayName("Overflow positive: clamp to Integer.MAX_VALUE")
    void overflowPositive() {
        assertEquals(Integer.MAX_VALUE, solution.myAtoi("91283472332"));
    }

    @Test
    @DisplayName("Overflow negative: clamp to Integer.MIN_VALUE")
    void overflowNegative() {
        assertEquals(Integer.MIN_VALUE, solution.myAtoi("-91283472332"));
    }
}
