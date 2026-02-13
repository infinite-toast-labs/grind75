package grind75.problems.easy;

import grind75.common.ListNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("LinkedList")
@Tag("Recursion")
@DisplayName("LeetCode #206 - Reverse Linked List")
class ReverseLinkedListTest {

    private ReverseLinkedList solution;

    @BeforeEach
    void setUp() {
        solution = new ReverseLinkedList();
    }

    @Test
    @DisplayName("Example 1: head=[1,2,3,4,5] → [5,4,3,2,1]")
    void example1() {
        ListNode head = ListNode.of(1, 2, 3, 4, 5);
        ListNode result = solution.reverseList(head);
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Example 2: head=[1,2] → [2,1]")
    void example2() {
        ListNode head = ListNode.of(1, 2);
        ListNode result = solution.reverseList(head);
        assertArrayEquals(new int[]{2, 1}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Example 3: head=[] → []")
    void example3() {
        ListNode result = solution.reverseList(null);
        assertArrayEquals(new int[]{}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Single node: head=[1] → [1]")
    void singleNode() {
        ListNode head = ListNode.of(1);
        ListNode result = solution.reverseList(head);
        assertArrayEquals(new int[]{1}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Three nodes: head=[1,2,3] → [3,2,1]")
    void threeNodes() {
        ListNode head = ListNode.of(1, 2, 3);
        ListNode result = solution.reverseList(head);
        assertArrayEquals(new int[]{3, 2, 1}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Negative values: head=[-1,-2,-3] → [-3,-2,-1]")
    void negativeValues() {
        ListNode head = ListNode.of(-1, -2, -3);
        ListNode result = solution.reverseList(head);
        assertArrayEquals(new int[]{-3, -2, -1}, ListNode.toArray(result));
    }
}
