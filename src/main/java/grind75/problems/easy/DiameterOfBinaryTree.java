package grind75.problems.easy;

import grind75.common.TreeNode;

/**
 * LeetCode #543 - Diameter of Binary Tree
 *
 * Difficulty: Easy
 * Category:   Tree, DFS
 * Link:       https://leetcode.com/problems/diameter-of-binary-tree/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given the root of a binary tree, return the length of the diameter of the
 * tree.
 *
 * The diameter of a binary tree is the length of the longest path between any
 * two nodes in a tree. This path may or may not pass through the root.
 *
 * The length of a path between two nodes is represented by the number of
 * edges between them.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [1,2,3,4,5]
 * Output: 3
 * Explanation: 3 is the length of the path [4,2,1,3] or [5,2,1,3].
 *
 * Input:  root = [1,2]
 * Output: 1
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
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
public class DiameterOfBinaryTree {

    public int diameterOfBinaryTree(TreeNode root) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        DiameterOfBinaryTree solution = new DiameterOfBinaryTree();
        TreeNode root = TreeNode.of(1, 2, 3, 4, 5);
        int result = solution.diameterOfBinaryTree(root);
        System.out.println("Input:    root = [1,2,3,4,5]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 3");
    }
}
