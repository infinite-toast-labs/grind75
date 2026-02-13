package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("HashTable")
@Tag("Greedy")
@Tag("Sorting")
@Tag("Heap")
@DisplayName("LeetCode #621 - Task Scheduler")
class TaskSchedulerTest {

    private TaskScheduler solution;

    @BeforeEach
    void setUp() {
        solution = new TaskScheduler();
    }

    @Test
    @DisplayName("Example 1: ['A','A','A','B','B','B'], n=2 → 8")
    void example1() {
        assertEquals(8, solution.leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2));
    }

    @Test
    @DisplayName("Example 2: ['A','C','A','B','D','B'], n=1 → 6")
    void example2() {
        assertEquals(6, solution.leastInterval(new char[]{'A', 'C', 'A', 'B', 'D', 'B'}, 1));
    }

    @Test
    @DisplayName("Example 3: ['A','A','A','B','B','B'], n=3 → 10")
    void example3() {
        assertEquals(10, solution.leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 3));
    }

    @Test
    @DisplayName("No cooldown: n=0 → tasks.length")
    void noCooldown() {
        assertEquals(6, solution.leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 0));
    }

    @Test
    @DisplayName("Single task: ['A'], n=2 → 1")
    void singleTask() {
        assertEquals(1, solution.leastInterval(new char[]{'A'}, 2));
    }

    @Test
    @DisplayName("All unique tasks: ['A','B','C','D'], n=2 → 4")
    void allUnique() {
        assertEquals(4, solution.leastInterval(new char[]{'A', 'B', 'C', 'D'}, 2));
    }

    @Test
    @DisplayName("One repeated task: ['A','A','A'], n=2 → 7")
    void oneRepeatedTask() {
        assertEquals(7, solution.leastInterval(new char[]{'A', 'A', 'A'}, 2));
    }
}
