package grind75.problems.easy;

import grind75.common.TreeNode;

/**
 * LeetCode #226 - Invert Binary Tree
 *
 * Difficulty: Easy
 * Category:   Tree, BFS, DFS
 * Link:       https://leetcode.com/problems/invert-binary-tree/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given the root of a binary tree, invert the tree, and return its root.
 *
 * Inverting a binary tree means that every left child is swapped with the
 * corresponding right child, for all nodes in the tree.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [4,2,7,1,3,6,9]
 * Output: [4,7,2,9,6,3,1]
 *
 * Input:  root = [2,1,3]
 * Output: [2,3,1]
 *
 * Input:  root = []
 * Output: []
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 100].
 * - -100 <= Node.val <= 100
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
public class InvertBinaryTree {

    public TreeNode invertTree(TreeNode root) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        InvertBinaryTree solution = new InvertBinaryTree();
        TreeNode root = TreeNode.of(4, 2, 7, 1, 3, 6, 9);
        TreeNode result = solution.invertTree(root);
        System.out.println("Input:    root = [4,2,7,1,3,6,9]");
        System.out.println("Output:   root node val = " + (result != null ? result.val : "null"));
        System.out.println("Expected: [4,7,2,9,6,3,1]");
    }
}
