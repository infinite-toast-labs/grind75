package grind75.problems.hard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("BinarySearch")
@Tag("DynamicProgramming")
@Tag("Sorting")
@DisplayName("LeetCode #1235 - Maximum Profit in Job Scheduling")
class MaximumProfitInJobSchedulingTest {

    private MaximumProfitInJobScheduling solution;

    @BeforeEach
    void setUp() {
        solution = new MaximumProfitInJobScheduling();
    }

    @Test
    @DisplayName("Example 1: startTime=[1,2,3,3], endTime=[3,4,5,6], profit=[50,10,40,70] -> 120")
    void example1() {
        assertEquals(120, solution.jobScheduling(
                new int[]{1, 2, 3, 3},
                new int[]{3, 4, 5, 6},
                new int[]{50, 10, 40, 70}));
    }

    @Test
    @DisplayName("Example 2: startTime=[1,2,3,4,6], endTime=[3,5,10,6,9], profit=[20,20,100,70,60] -> 150")
    void example2() {
        assertEquals(150, solution.jobScheduling(
                new int[]{1, 2, 3, 4, 6},
                new int[]{3, 5, 10, 6, 9},
                new int[]{20, 20, 100, 70, 60}));
    }

    @Test
    @DisplayName("Example 3: startTime=[1,1,1], endTime=[2,3,4], profit=[5,6,4] -> 6")
    void example3() {
        assertEquals(6, solution.jobScheduling(
                new int[]{1, 1, 1},
                new int[]{2, 3, 4},
                new int[]{5, 6, 4}));
    }

    @Test
    @DisplayName("Single job: startTime=[1], endTime=[2], profit=[50] -> 50")
    void singleJob() {
        assertEquals(50, solution.jobScheduling(
                new int[]{1},
                new int[]{2},
                new int[]{50}));
    }

    @Test
    @DisplayName("Non-overlapping jobs: startTime=[1,3,5], endTime=[2,4,6], profit=[10,20,30] -> 60")
    void nonOverlapping() {
        assertEquals(60, solution.jobScheduling(
                new int[]{1, 3, 5},
                new int[]{2, 4, 6},
                new int[]{10, 20, 30}));
    }

    @Test
    @DisplayName("All overlapping: startTime=[1,1,1], endTime=[10,10,10], profit=[1,2,3] -> 3")
    void allOverlapping() {
        assertEquals(3, solution.jobScheduling(
                new int[]{1, 1, 1},
                new int[]{10, 10, 10},
                new int[]{1, 2, 3}));
    }

    @Test
    @DisplayName("Edge-touching jobs: startTime=[1,2], endTime=[2,3], profit=[100,200] -> 300")
    void edgeTouching() {
        assertEquals(300, solution.jobScheduling(
                new int[]{1, 2},
                new int[]{2, 3},
                new int[]{100, 200}));
    }
}
