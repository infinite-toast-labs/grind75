package grind75.problems.medium;

import grind75.common.TreeNode;

import java.util.List;

/**
 * LeetCode #199 - Binary Tree Right Side View
 *
 * Difficulty: Medium
 * Category:   Tree, BFS, DFS
 * Link:       https://leetcode.com/problems/binary-tree-right-side-view/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given the root of a binary tree, imagine yourself standing on the right side
 * of it, return the values of the nodes you can see ordered from top to bottom.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [1,2,3,null,5,null,4]
 * Output: [1,3,4]
 *
 * Input:  root = [1,2,3,4,null,null,null,5]
 * Output: [1,3,4,5]
 *
 * Input:  root = [1,null,3]
 * Output: [1,3]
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
public class BinaryTreeRightSideView {

    public List<Integer> rightSideView(TreeNode root) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        BinaryTreeRightSideView solution = new BinaryTreeRightSideView();
        TreeNode root = TreeNode.of(1, 2, 3, null, 5, null, 4);
        List<Integer> result = solution.rightSideView(root);
        System.out.println("Input:    root = [1,2,3,null,5,null,4]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: [1, 3, 4]");
    }
}
