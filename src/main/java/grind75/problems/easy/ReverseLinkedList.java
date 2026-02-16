package grind75.problems.easy;

import grind75.common.ListNode;

/**
 * LeetCode #206 - Reverse Linked List
 *
 * Difficulty: Easy
 * Category:   Linked List, Recursion
 * Link:       https://leetcode.com/problems/reverse-linked-list/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given the head of a singly linked list, reverse the list, and return the
 * reversed list.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  head = [1,2,3,4,5]
 * Output: [5,4,3,2,1]
 *
 * Input:  head = [1,2]
 * Output: [2,1]
 *
 * Input:  head = []
 * Output: []
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the list is the range [0, 5000].
 * - -5000 <= Node.val <= 5000
 *
 * Follow up: A linked list can be reversed either iteratively or recursively.
 * Could you implement both?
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
public class ReverseLinkedList {

    public ListNode reverseList(ListNode head) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        ReverseLinkedList solution = new ReverseLinkedList();
        ListNode head = ListNode.of(1, 2, 3, 4, 5);
        ListNode result = solution.reverseList(head);
        int[] output = ListNode.toArray(result);
        System.out.println("Input:    head = [1,2,3,4,5]");
        System.out.print("Output:   [");
        for (int i = 0; i < output.length; i++) {
            System.out.print(output[i] + (i < output.length - 1 ? "," : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [5,4,3,2,1]");
    }
}
