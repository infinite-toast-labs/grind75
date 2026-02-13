package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Stack")
@Tag("Design")
@DisplayName("LeetCode #155 - Min Stack")
class MinStackTest {

    private MinStack minStack;

    @BeforeEach
    void setUp() {
        minStack = new MinStack();
    }

    @Test
    @DisplayName("Example: push(-2), push(0), push(-3), getMin→-3, pop, top→0, getMin→-2")
    void example1() {
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        assertEquals(-3, minStack.getMin());
        minStack.pop();
        assertEquals(0, minStack.top());
        assertEquals(-2, minStack.getMin());
    }

    @Test
    @DisplayName("Single element: push(5), top→5, getMin→5")
    void singleElement() {
        minStack.push(5);
        assertEquals(5, minStack.top());
        assertEquals(5, minStack.getMin());
    }

    @Test
    @DisplayName("Ascending order: push(1), push(2), push(3), getMin→1")
    void ascendingOrder() {
        minStack.push(1);
        minStack.push(2);
        minStack.push(3);
        assertEquals(1, minStack.getMin());
        assertEquals(3, minStack.top());
    }

    @Test
    @DisplayName("Descending order: push(3), push(2), push(1), getMin→1, pop, getMin→2")
    void descendingOrder() {
        minStack.push(3);
        minStack.push(2);
        minStack.push(1);
        assertEquals(1, minStack.getMin());
        minStack.pop();
        assertEquals(2, minStack.getMin());
    }

    @Test
    @DisplayName("Duplicate minimums: push(1), push(1), pop, getMin→1")
    void duplicateMinimums() {
        minStack.push(1);
        minStack.push(1);
        assertEquals(1, minStack.getMin());
        minStack.pop();
        assertEquals(1, minStack.getMin());
    }

    @Test
    @DisplayName("Large values: push(Integer.MAX_VALUE), push(Integer.MIN_VALUE), getMin→MIN_VALUE")
    void largeValues() {
        minStack.push(Integer.MAX_VALUE);
        minStack.push(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, minStack.getMin());
        minStack.pop();
        assertEquals(Integer.MAX_VALUE, minStack.getMin());
    }
}
