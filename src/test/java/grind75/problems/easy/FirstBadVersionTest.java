package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("BinarySearch")
@DisplayName("LeetCode #278 - First Bad Version")
class FirstBadVersionTest {

    private FirstBadVersion solution;

    @BeforeEach
    void setUp() {
        solution = new FirstBadVersion();
    }

    @Test
    @DisplayName("Example 1: n=5, bad=4 → 4")
    void example1() {
        solution.setBadVersion(4);
        assertEquals(4, solution.firstBadVersion(5));
    }

    @Test
    @DisplayName("Example 2: n=1, bad=1 → 1")
    void example2() {
        solution.setBadVersion(1);
        assertEquals(1, solution.firstBadVersion(1));
    }

    @Test
    @DisplayName("Bad version is the last: n=10, bad=10 → 10")
    void badIsLast() {
        solution.setBadVersion(10);
        assertEquals(10, solution.firstBadVersion(10));
    }

    @Test
    @DisplayName("Bad version is the first: n=10, bad=1 → 1")
    void badIsFirst() {
        solution.setBadVersion(1);
        assertEquals(1, solution.firstBadVersion(10));
    }

    @Test
    @DisplayName("Bad version in the middle: n=100, bad=50 → 50")
    void badInMiddle() {
        solution.setBadVersion(50);
        assertEquals(50, solution.firstBadVersion(100));
    }

    @Test
    @DisplayName("Large n: n=2147483647, bad=2147483647 → 2147483647")
    void largeN() {
        solution.setBadVersion(2147483647);
        assertEquals(2147483647, solution.firstBadVersion(2147483647));
    }

    @Test
    @DisplayName("Two versions: n=2, bad=2 → 2")
    void twoVersions() {
        solution.setBadVersion(2);
        assertEquals(2, solution.firstBadVersion(2));
    }
}
