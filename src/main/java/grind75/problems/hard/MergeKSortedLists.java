package grind75.problems.hard;

import grind75.common.ListNode;

/**
 * LeetCode #23 - Merge k Sorted Lists
 *
 * Difficulty: Hard
 * Category:   Linked List, Divide and Conquer, Heap (Priority Queue), Merge Sort
 * Link:       https://leetcode.com/problems/merge-k-sorted-lists/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * You are given an array of k linked-lists lists, each linked-list is sorted
 * in ascending order.
 *
 * Merge all the linked-lists into one sorted linked-list and return it.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  lists = [[1,4,5],[1,3,4],[2,6]]
 * Output: [1,1,2,3,4,4,5,6]
 *
 * Input:  lists = []
 * Output: []
 *
 * Input:  lists = [[]]
 * Output: []
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - k == lists.length
 * - 0 <= k <= 10^4
 * - 0 <= lists[i].length <= 500
 * - -10^4 <= lists[i][j] <= 10^4
 * - lists[i] is sorted in ascending order.
 * - The sum of lists[i].length will not exceed 10^4.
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
public class MergeKSortedLists {

    public ListNode mergeKLists(ListNode[] lists) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        MergeKSortedLists solution = new MergeKSortedLists();
        ListNode[] lists = new ListNode[]{
                ListNode.of(1, 4, 5),
                ListNode.of(1, 3, 4),
                ListNode.of(2, 6)
        };
        ListNode result = solution.mergeKLists(lists);
        int[] arr = ListNode.toArray(result);
        System.out.println("Input:    lists = [[1,4,5],[1,3,4],[2,6]]");
        System.out.print("Output:   [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? "," : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [1,1,2,3,4,4,5,6]");
    }
}
