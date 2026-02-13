package grind75.problems.hard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("TwoPointers")
@Tag("Design")
@Tag("Sorting")
@Tag("Heap")
@DisplayName("LeetCode #295 - Find Median from Data Stream")
class MedianFinderTest {

    private MedianFinder medianFinder;

    @BeforeEach
    void setUp() {
        medianFinder = new MedianFinder();
    }

    @Test
    @DisplayName("Example 1: addNum(1), addNum(2) -> median 1.5, addNum(3) -> median 2.0")
    void example1() {
        medianFinder.addNum(1);
        medianFinder.addNum(2);
        assertEquals(1.5, medianFinder.findMedian(), 1e-5);
        medianFinder.addNum(3);
        assertEquals(2.0, medianFinder.findMedian(), 1e-5);
    }

    @Test
    @DisplayName("Single element: addNum(5) -> median 5.0")
    void singleElement() {
        medianFinder.addNum(5);
        assertEquals(5.0, medianFinder.findMedian(), 1e-5);
    }

    @Test
    @DisplayName("Two elements even median: addNum(-1), addNum(-2) -> median -1.5")
    void negativeNumbers() {
        medianFinder.addNum(-1);
        medianFinder.addNum(-2);
        assertEquals(-1.5, medianFinder.findMedian(), 1e-5);
    }

    @Test
    @DisplayName("Sequence of adds: 6,10,2,6,5 -> median 6.0")
    void sequenceOfAdds() {
        medianFinder.addNum(6);
        medianFinder.addNum(10);
        medianFinder.addNum(2);
        medianFinder.addNum(6);
        medianFinder.addNum(5);
        assertEquals(6.0, medianFinder.findMedian(), 1e-5);
    }

    @Test
    @DisplayName("Duplicates: addNum(1), addNum(1), addNum(1) -> median 1.0")
    void duplicates() {
        medianFinder.addNum(1);
        medianFinder.addNum(1);
        medianFinder.addNum(1);
        assertEquals(1.0, medianFinder.findMedian(), 1e-5);
    }

    @Test
    @DisplayName("Increasing median check: add 1..4 checking median each time")
    void increasingSequence() {
        medianFinder.addNum(1);
        assertEquals(1.0, medianFinder.findMedian(), 1e-5);
        medianFinder.addNum(2);
        assertEquals(1.5, medianFinder.findMedian(), 1e-5);
        medianFinder.addNum(3);
        assertEquals(2.0, medianFinder.findMedian(), 1e-5);
        medianFinder.addNum(4);
        assertEquals(2.5, medianFinder.findMedian(), 1e-5);
    }
}
