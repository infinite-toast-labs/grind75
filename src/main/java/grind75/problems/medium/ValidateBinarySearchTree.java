package grind75.problems.medium;

import grind75.common.TreeNode;

/**
 * LeetCode #98 - Validate Binary Search Tree
 *
 * Difficulty: Medium
 * Category:   Tree, BST, DFS
 * Link:       https://leetcode.com/problems/validate-binary-search-tree/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given the root of a binary tree, determine if it is a valid binary search
 * tree (BST).
 *
 * A valid BST is defined as follows:
 * - The left subtree of a node contains only nodes with keys less than the
 *   node's key.
 * - The right subtree of a node contains only nodes with keys greater than
 *   the node's key.
 * - Both the left and right subtrees must also be binary search trees.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [2,1,3]
 * Output: true
 *
 * Input:  root = [5,1,4,null,null,3,6]
 * Output: false
 * Explanation: The root node's value is 5 but its right child's value is 4.
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
 * - -2^31 <= Node.val <= 2^31 - 1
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
public class ValidateBinarySearchTree {

    public boolean isValidBST(TreeNode root) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        ValidateBinarySearchTree solution = new ValidateBinarySearchTree();
        TreeNode root = TreeNode.of(2, 1, 3);
        boolean result = solution.isValidBST(root);
        System.out.println("Input:    root = [2,1,3]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: true");
    }
}
