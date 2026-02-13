package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("Math")
@Tag("BitManipulation")
@DisplayName("LeetCode #67 - Add Binary")
class AddBinaryTest {

    private AddBinary solution;

    @BeforeEach
    void setUp() {
        solution = new AddBinary();
    }

    @Test
    @DisplayName("Example 1: a=\"11\", b=\"1\" → \"100\"")
    void example1() {
        assertEquals("100", solution.addBinary("11", "1"));
    }

    @Test
    @DisplayName("Example 2: a=\"1010\", b=\"1011\" → \"10101\"")
    void example2() {
        assertEquals("10101", solution.addBinary("1010", "1011"));
    }

    @Test
    @DisplayName("Both zeros: a=\"0\", b=\"0\" → \"0\"")
    void bothZeros() {
        assertEquals("0", solution.addBinary("0", "0"));
    }

    @Test
    @DisplayName("One zero: a=\"1\", b=\"0\" → \"1\"")
    void oneZero() {
        assertEquals("1", solution.addBinary("1", "0"));
    }

    @Test
    @DisplayName("Carry propagation: a=\"1111\", b=\"1\" → \"10000\"")
    void carryPropagation() {
        assertEquals("10000", solution.addBinary("1111", "1"));
    }

    @Test
    @DisplayName("Different lengths: a=\"100\", b=\"110010\" → \"110110\"")
    void differentLengths() {
        assertEquals("110110", solution.addBinary("100", "110010"));
    }

    @Test
    @DisplayName("Both ones: a=\"1\", b=\"1\" → \"10\"")
    void bothOnes() {
        assertEquals("10", solution.addBinary("1", "1"));
    }
}
