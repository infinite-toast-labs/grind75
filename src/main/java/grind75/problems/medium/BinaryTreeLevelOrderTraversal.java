package grind75.problems.medium;

import grind75.common.TreeNode;

import java.util.List;

/**
 * LeetCode #102 - Binary Tree Level Order Traversal
 *
 * Difficulty: Medium
 * Category:   Tree, BFS
 * Link:       https://leetcode.com/problems/binary-tree-level-order-traversal/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given the root of a binary tree, return the level order traversal of its
 * nodes' values. (i.e., from left to right, level by level).
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [3,9,20,null,null,15,7]
 * Output: [[3],[9,20],[15,7]]
 *
 * Input:  root = [1]
 * Output: [[1]]
 *
 * Input:  root = []
 * Output: []
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 2000].
 * - -1000 <= Node.val <= 1000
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
public class BinaryTreeLevelOrderTraversal {

    public List<List<Integer>> levelOrder(TreeNode root) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        BinaryTreeLevelOrderTraversal solution = new BinaryTreeLevelOrderTraversal();
        TreeNode root = TreeNode.of(3, 9, 20, null, null, 15, 7);
        List<List<Integer>> result = solution.levelOrder(root);
        System.out.println("Input:    root = [3,9,20,null,null,15,7]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: [[3],[9,20],[15,7]]");
    }
}
