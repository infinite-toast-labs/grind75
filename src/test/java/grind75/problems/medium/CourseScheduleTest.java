package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Graph")
@Tag("BFS")
@Tag("DFS")
@Tag("TopologicalSort")
@DisplayName("LeetCode #207 - Course Schedule")
class CourseScheduleTest {

    private CourseSchedule solution;

    @BeforeEach
    void setUp() {
        solution = new CourseSchedule();
    }

    @Test
    @DisplayName("Example 1: numCourses=2, prerequisites=[[1,0]] → true")
    void example1() {
        assertTrue(solution.canFinish(2, new int[][]{{1, 0}}));
    }

    @Test
    @DisplayName("Example 2: numCourses=2, prerequisites=[[1,0],[0,1]] → false")
    void example2() {
        assertFalse(solution.canFinish(2, new int[][]{{1, 0}, {0, 1}}));
    }

    @Test
    @DisplayName("No prerequisites: numCourses=3, prerequisites=[] → true")
    void noPrerequisites() {
        assertTrue(solution.canFinish(3, new int[][]{}));
    }

    @Test
    @DisplayName("Single course: numCourses=1, prerequisites=[] → true")
    void singleCourse() {
        assertTrue(solution.canFinish(1, new int[][]{}));
    }

    @Test
    @DisplayName("Chain of courses: numCourses=4, prerequisites=[[1,0],[2,1],[3,2]] → true")
    void chainOfCourses() {
        assertTrue(solution.canFinish(4, new int[][]{{1, 0}, {2, 1}, {3, 2}}));
    }

    @Test
    @DisplayName("Cycle in larger graph: numCourses=3, prerequisites=[[0,1],[1,2],[2,0]] → false")
    void cycleInLargerGraph() {
        assertFalse(solution.canFinish(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}));
    }

    @Test
    @DisplayName("Disconnected graph: numCourses=4, prerequisites=[[1,0],[3,2]] → true")
    void disconnectedGraph() {
        assertTrue(solution.canFinish(4, new int[][]{{1, 0}, {3, 2}}));
    }
}
