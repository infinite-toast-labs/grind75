package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Stack")
@Tag("Queue")
@Tag("Design")
@DisplayName("LeetCode #232 - Implement Queue using Stacks")
class MyQueueTest {

    private MyQueue queue;

    @BeforeEach
    void setUp() {
        queue = new MyQueue();
    }

    @Test
    @DisplayName("Example 1: push(1), push(2), peek()=1, pop()=1, empty()=false")
    void example1() {
        queue.push(1);
        queue.push(2);
        assertEquals(1, queue.peek());
        assertEquals(1, queue.pop());
        assertFalse(queue.empty());
    }

    @Test
    @DisplayName("Empty queue: new queue is empty")
    void emptyQueue() {
        assertTrue(queue.empty());
    }

    @Test
    @DisplayName("Push then pop all: queue becomes empty")
    void pushThenPopAll() {
        queue.push(1);
        queue.push(2);
        queue.push(3);
        assertEquals(1, queue.pop());
        assertEquals(2, queue.pop());
        assertEquals(3, queue.pop());
        assertTrue(queue.empty());
    }

    @Test
    @DisplayName("Interleaved push and pop: FIFO order maintained")
    void interleavedPushAndPop() {
        queue.push(1);
        queue.push(2);
        assertEquals(1, queue.pop());
        queue.push(3);
        assertEquals(2, queue.pop());
        assertEquals(3, queue.pop());
        assertTrue(queue.empty());
    }

    @Test
    @DisplayName("Peek does not remove: peek returns same value repeatedly")
    void peekDoesNotRemove() {
        queue.push(5);
        assertEquals(5, queue.peek());
        assertEquals(5, queue.peek());
        assertFalse(queue.empty());
    }

    @Test
    @DisplayName("Single element: push and pop single element")
    void singleElement() {
        queue.push(9);
        assertFalse(queue.empty());
        assertEquals(9, queue.peek());
        assertEquals(9, queue.pop());
        assertTrue(queue.empty());
    }

    @Test
    @DisplayName("Multiple pushes then peeks: peek always returns front")
    void multiplePushesThenPeeks() {
        queue.push(1);
        queue.push(2);
        queue.push(3);
        assertEquals(1, queue.peek());
        assertEquals(1, queue.pop());
        assertEquals(2, queue.peek());
    }
}
