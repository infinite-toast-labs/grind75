package grind75.problems.easy;

import grind75.common.TreeNode;

/**
 * LeetCode #235 - Lowest Common Ancestor of a Binary Search Tree
 *
 * Difficulty: Easy
 * Category:   Tree, BST, DFS
 * Link:       https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given a binary search tree (BST), find the lowest common ancestor (LCA)
 * node of two given nodes in the BST.
 *
 * According to the definition of LCA on Wikipedia: "The lowest common
 * ancestor is defined between two nodes p and q as the lowest node in T
 * that has both p and q as descendants (where we allow a node to be a
 * descendant of itself)."
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
 * Output: 6
 * Explanation: The LCA of nodes 2 and 8 is 6.
 *
 * Input:  root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
 * Output: 2
 * Explanation: The LCA of nodes 2 and 4 is 2, since a node can be a
 *              descendant of itself according to the LCA definition.
 *
 * Input:  root = [2,1], p = 2, q = 1
 * Output: 2
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [2, 10^5].
 * - -10^9 <= Node.val <= 10^9
 * - All Node.val are unique.
 * - p != q
 * - p and q will exist in the BST.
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
public class LowestCommonAncestorBST {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        LowestCommonAncestorBST solution = new LowestCommonAncestorBST();
        TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.find(root, 2);
        TreeNode q = TreeNode.find(root, 8);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        System.out.println("Input:    root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8");
        System.out.println("Output:   " + (result != null ? result.val : "null"));
        System.out.println("Expected: 6");
    }
}
