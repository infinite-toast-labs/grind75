package grind75.problems.easy;

import grind75.common.TreeNode;

/**
 * LeetCode #110 - Balanced Binary Tree
 *
 * Difficulty: Easy
 * Category:   Tree, DFS
 * Link:       https://leetcode.com/problems/balanced-binary-tree/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given a binary tree, determine if it is height-balanced.
 *
 * A height-balanced binary tree is a binary tree in which the depth of
 * the two subtrees of every node never differs by more than one.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [3,9,20,null,null,15,7]
 * Output: true
 *
 * Input:  root = [1,2,2,3,3,null,null,4,4]
 * Output: false
 *
 * Input:  root = []
 * Output: true
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 5000].
 * - -10^4 <= Node.val <= 10^4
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
public class BalancedBinaryTree {

    public boolean isBalanced(TreeNode root) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        BalancedBinaryTree solution = new BalancedBinaryTree();
        TreeNode root = TreeNode.of(3, 9, 20, null, null, 15, 7);
        boolean result = solution.isBalanced(root);
        System.out.println("Input:    root = [3,9,20,null,null,15,7]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: true");
    }
}
