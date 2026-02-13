package grind75.problems.easy;

import grind75.common.ListNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("LinkedList")
@Tag("TwoPointers")
@DisplayName("LeetCode #876 - Middle of the Linked List")
class MiddleOfLinkedListTest {

    private MiddleOfLinkedList solution;

    @BeforeEach
    void setUp() {
        solution = new MiddleOfLinkedList();
    }

    @Test
    @DisplayName("Example 1: head=[1,2,3,4,5] → [3,4,5]")
    void example1() {
        ListNode head = ListNode.of(1, 2, 3, 4, 5);
        ListNode result = solution.middleNode(head);
        assertArrayEquals(new int[]{3, 4, 5}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Example 2: head=[1,2,3,4,5,6] → [4,5,6]")
    void example2() {
        ListNode head = ListNode.of(1, 2, 3, 4, 5, 6);
        ListNode result = solution.middleNode(head);
        assertArrayEquals(new int[]{4, 5, 6}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Single node: head=[1] → [1]")
    void singleNode() {
        ListNode head = ListNode.of(1);
        ListNode result = solution.middleNode(head);
        assertArrayEquals(new int[]{1}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Two nodes: head=[1,2] → [2]")
    void twoNodes() {
        ListNode head = ListNode.of(1, 2);
        ListNode result = solution.middleNode(head);
        assertArrayEquals(new int[]{2}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Three nodes: head=[1,2,3] → [2,3]")
    void threeNodes() {
        ListNode head = ListNode.of(1, 2, 3);
        ListNode result = solution.middleNode(head);
        assertArrayEquals(new int[]{2, 3}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Four nodes: head=[1,2,3,4] → [3,4]")
    void fourNodes() {
        ListNode head = ListNode.of(1, 2, 3, 4);
        ListNode result = solution.middleNode(head);
        assertArrayEquals(new int[]{3, 4}, ListNode.toArray(result));
    }
}
