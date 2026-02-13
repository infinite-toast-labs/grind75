package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("DynamicProgramming")
@Tag("Math")
@DisplayName("LeetCode #70 - Climbing Stairs")
class ClimbingStairsTest {

    private ClimbingStairs solution;

    @BeforeEach
    void setUp() {
        solution = new ClimbingStairs();
    }

    @Test
    @DisplayName("Example 1: n=2 → 2")
    void example1() {
        assertEquals(2, solution.climbStairs(2));
    }

    @Test
    @DisplayName("Example 2: n=3 → 3")
    void example2() {
        assertEquals(3, solution.climbStairs(3));
    }

    @Test
    @DisplayName("Single step: n=1 → 1")
    void singleStep() {
        assertEquals(1, solution.climbStairs(1));
    }

    @Test
    @DisplayName("Four steps: n=4 → 5")
    void fourSteps() {
        assertEquals(5, solution.climbStairs(4));
    }

    @Test
    @DisplayName("Five steps: n=5 → 8")
    void fiveSteps() {
        assertEquals(8, solution.climbStairs(5));
    }

    @Test
    @DisplayName("Ten steps: n=10 → 89")
    void tenSteps() {
        assertEquals(89, solution.climbStairs(10));
    }

    @Test
    @DisplayName("Max constraint: n=45 → 1836311903")
    void maxConstraint() {
        assertEquals(1836311903, solution.climbStairs(45));
    }
}
