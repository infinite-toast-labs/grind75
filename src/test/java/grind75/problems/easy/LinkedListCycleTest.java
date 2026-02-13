package grind75.problems.easy;

import grind75.common.ListNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("LinkedList")
@Tag("TwoPointers")
@DisplayName("LeetCode #141 - Linked List Cycle")
class LinkedListCycleTest {

    private LinkedListCycle solution;

    @BeforeEach
    void setUp() {
        solution = new LinkedListCycle();
    }

    @Test
    @DisplayName("Example 1: [3,2,0,-4] with cycle at pos=1 -> true")
    void example1() {
        ListNode head = new ListNode(3);
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(0);
        ListNode node3 = new ListNode(-4);
        head.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = node1; // cycle to pos=1
        assertTrue(solution.hasCycle(head));
    }

    @Test
    @DisplayName("Example 2: [1,2] with cycle at pos=0 -> true")
    void example2() {
        ListNode head = new ListNode(1);
        ListNode node1 = new ListNode(2);
        head.next = node1;
        node1.next = head; // cycle to pos=0
        assertTrue(solution.hasCycle(head));
    }

    @Test
    @DisplayName("Example 3: [1] with no cycle -> false")
    void example3() {
        ListNode head = new ListNode(1);
        assertFalse(solution.hasCycle(head));
    }

    @Test
    @DisplayName("Empty list: null -> false")
    void emptyList() {
        assertFalse(solution.hasCycle(null));
    }

    @Test
    @DisplayName("No cycle: [1,2,3,4,5] -> false")
    void noCycle() {
        ListNode head = ListNode.of(1, 2, 3, 4, 5);
        assertFalse(solution.hasCycle(head));
    }

    @Test
    @DisplayName("Self-cycle: single node points to itself -> true")
    void selfCycle() {
        ListNode head = new ListNode(1);
        head.next = head;
        assertTrue(solution.hasCycle(head));
    }

    @Test
    @DisplayName("Cycle at tail to head: [1,2,3] tail points to head -> true")
    void cycleAtTailToHead() {
        ListNode head = new ListNode(1);
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(3);
        head.next = node1;
        node1.next = node2;
        node2.next = head; // cycle to pos=0
        assertTrue(solution.hasCycle(head));
    }
}
