package grind75.problems.easy;

import grind75.common.TreeNode;

/**
 * LeetCode #104 - Maximum Depth of Binary Tree
 *
 * Difficulty: Easy
 * Category:   Tree, BFS, DFS
 * Link:       https://leetcode.com/problems/maximum-depth-of-binary-tree/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given the root of a binary tree, return its maximum depth.
 *
 * A binary tree's maximum depth is the number of nodes along the longest path
 * from the root node down to the farthest leaf node.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [3,9,20,null,null,15,7]
 * Output: 3
 *
 * Input:  root = [1,null,2]
 * Output: 2
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 10^4].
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
public class MaximumDepthOfBinaryTree {

    public int maxDepth(TreeNode root) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        MaximumDepthOfBinaryTree solution = new MaximumDepthOfBinaryTree();
        TreeNode root = TreeNode.of(3, 9, 20, null, null, 15, 7);
        int result = solution.maxDepth(root);
        System.out.println("Input:    root = [3,9,20,null,null,15,7]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 3");
    }
}
