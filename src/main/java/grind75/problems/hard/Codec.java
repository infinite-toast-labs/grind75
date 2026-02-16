package grind75.problems.hard;

import grind75.common.TreeNode;

/**
 * LeetCode #297 - Serialize and Deserialize Binary Tree
 *
 * Difficulty: Hard
 * Category:   Tree, String, BFS, DFS, Design
 * Link:       https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Serialization is the process of converting a data structure or object into a
 * sequence of bits so that it can be stored in a file or memory buffer, or
 * transmitted across a network connection link to be reconstructed later in
 * the same or another computer environment.
 *
 * Design an algorithm to serialize and deserialize a binary tree. There is no
 * restriction on how your serialization/deserialization algorithm should work.
 * You just need to ensure that a binary tree can be serialized to a string and
 * this string can be deserialized to the original tree structure.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  root = [1,2,3,null,null,4,5]
 * Output: [1,2,3,null,null,4,5]
 *
 * Input:  root = []
 * Output: []
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 10^4].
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
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        Codec codec = new Codec();
        TreeNode root = TreeNode.of(1, 2, 3, null, null, 4, 5);
        System.out.println("Input:    root = [1,2,3,null,null,4,5]");
        String serialized = codec.serialize(root);
        System.out.println("Serialized:   " + serialized);
        TreeNode deserialized = codec.deserialize(serialized);
        System.out.println("Deserialized: (tree reconstructed)");
    }
}
