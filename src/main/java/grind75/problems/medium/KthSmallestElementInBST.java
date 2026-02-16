package grind75.problems.medium;

import grind75.common.TreeNode;

/**
 * LeetCode #230 - Kth Smallest Element in a BST
 *
 * Difficulty: Medium
 * Category:   Tree, BST, DFS
 * Link:       https://leetcode.com/problems/kth-smallest-element-in-a-bst/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given the root of a binary search tree, and an integer k, return the kth
 * smallest value (1-indexed) of all the values of the nodes in the tree.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [3,1,4,null,2], k = 1
 * Output: 1
 *
 * Input:  root = [5,3,6,2,4,null,null,1], k = 3
 * Output: 3
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is n.
 * - 1 <= k <= n <= 10^4
 * - 0 <= Node.val <= 10^4
 *
 * Follow up: If the BST is modified often (i.e., we can do insert and delete
 * operations) and you need to find the kth smallest frequently, how would you
 * optimize?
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
public class KthSmallestElementInBST {

    public int kthSmallest(TreeNode root, int k) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        KthSmallestElementInBST solution = new KthSmallestElementInBST();
        TreeNode root = TreeNode.of(3, 1, 4, null, 2);
        int result = solution.kthSmallest(root, 1);
        System.out.println("Input:    root = [3,1,4,null,2], k = 1");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 1");
    }
}
