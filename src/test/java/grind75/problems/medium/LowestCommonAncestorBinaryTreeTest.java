package grind75.problems.medium;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("DFS")
@DisplayName("LeetCode #236 - Lowest Common Ancestor of a Binary Tree")
class LowestCommonAncestorBinaryTreeTest {

    private LowestCommonAncestorBinaryTree solution;

    @BeforeEach
    void setUp() {
        solution = new LowestCommonAncestorBinaryTree();
    }

    @Test
    @DisplayName("Example 1: root=[3,5,1,6,2,0,8,null,null,7,4], p=5, q=1 → 3")
    void example1() {
        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        TreeNode p = TreeNode.find(root, 5);
        TreeNode q = TreeNode.find(root, 1);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertEquals(3, result.val);
    }

    @Test
    @DisplayName("Example 2: root=[3,5,1,6,2,0,8,null,null,7,4], p=5, q=4 → 5")
    void example2() {
        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        TreeNode p = TreeNode.find(root, 5);
        TreeNode q = TreeNode.find(root, 4);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertEquals(5, result.val);
    }

    @Test
    @DisplayName("Example 3: root=[1,2], p=1, q=2 → 1")
    void example3() {
        TreeNode root = TreeNode.of(1, 2);
        TreeNode p = TreeNode.find(root, 1);
        TreeNode q = TreeNode.find(root, 2);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertEquals(1, result.val);
    }

    @Test
    @DisplayName("Both nodes are leaves: p=6, q=4 → 5")
    void bothLeaves() {
        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        TreeNode p = TreeNode.find(root, 6);
        TreeNode q = TreeNode.find(root, 4);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertEquals(5, result.val);
    }

    @Test
    @DisplayName("Nodes in different subtrees: p=7, q=0 → 3")
    void differentSubtrees() {
        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        TreeNode p = TreeNode.find(root, 7);
        TreeNode q = TreeNode.find(root, 0);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertEquals(3, result.val);
    }

    @Test
    @DisplayName("Adjacent nodes: p=2, q=7 → 2")
    void adjacentNodes() {
        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        TreeNode p = TreeNode.find(root, 2);
        TreeNode q = TreeNode.find(root, 7);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertEquals(2, result.val);
    }
}
