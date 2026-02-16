package grind75.problems.medium;

import grind75.common.TreeNode;

/**
 * LeetCode #236 - Lowest Common Ancestor of a Binary Tree
 *
 * Difficulty: Medium
 * Category:   Tree, DFS
 * Link:       https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given a binary tree, find the lowest common ancestor (LCA) of two given nodes
 * in the tree.
 *
 * According to the definition of LCA on Wikipedia: "The lowest common ancestor is
 * defined between two nodes p and q as the lowest node in T that has both p and q
 * as descendants (where we allow a node to be a descendant of itself)."
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
 * Output: 3
 * Explanation: The LCA of nodes 5 and 1 is 3.
 *
 * Input:  root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
 * Output: 5
 * Explanation: The LCA of nodes 5 and 4 is 5, since a node can be a descendant
 * of itself according to the LCA definition.
 *
 * Input:  root = [1,2], p = 1, q = 2
 * Output: 1
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [2, 10^5].
 * - -10^9 <= Node.val <= 10^9
 * - All Node.val are unique.
 * - p != q
 * - p and q will exist in the tree.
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
public class LowestCommonAncestorBinaryTree {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        LowestCommonAncestorBinaryTree solution = new LowestCommonAncestorBinaryTree();
        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        TreeNode p = TreeNode.find(root, 5);
        TreeNode q = TreeNode.find(root, 1);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        System.out.println("Input:    root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1");
        System.out.println("Output:   " + (result != null ? result.val : "null"));
        System.out.println("Expected: 3");
    }
}
