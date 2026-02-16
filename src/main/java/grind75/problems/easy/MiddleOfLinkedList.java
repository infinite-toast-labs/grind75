package grind75.problems.easy;

import grind75.common.ListNode;

/**
 * LeetCode #876 - Middle of the Linked List
 *
 * Difficulty: Easy
 * Category:   Linked List, Two Pointers
 * Link:       https://leetcode.com/problems/middle-of-the-linked-list/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given the head of a singly linked list, return the middle node of the
 * linked list.
 *
 * If there are two middle nodes, return the second middle node.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  head = [1,2,3,4,5]
 * Output: [3,4,5]
 * Explanation: The middle node of the list is node 3.
 *
 * Input:  head = [1,2,3,4,5,6]
 * Output: [4,5,6]
 * Explanation: Since the list has two middle nodes with values 3 and 4,
 *              we return the second one.
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the list is in the range [1, 100].
 * - 1 <= Node.val <= 100
 *
 * ─────────────────────────────────────────────
 * Notes:
 *
 * Intuition:
 *
 *
 * Approach:
 *
 *
 * Complexity:
 * - Time:
 * - Space:
 */
public class MiddleOfLinkedList {

    public ListNode middleNode(ListNode head) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        MiddleOfLinkedList solution = new MiddleOfLinkedList();
        ListNode head = ListNode.of(1, 2, 3, 4, 5);
        ListNode result = solution.middleNode(head);
        int[] output = ListNode.toArray(result);
        System.out.println("Input:    head = [1,2,3,4,5]");
        System.out.print("Output:   [");
        for (int i = 0; i < output.length; i++) {
            System.out.print(output[i] + (i < output.length - 1 ? "," : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [3,4,5]");
    }
}
