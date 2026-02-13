package grind75.problems.easy;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("BST")
@Tag("DFS")
@DisplayName("LeetCode #235 - Lowest Common Ancestor of a Binary Search Tree")
class LowestCommonAncestorBSTTest {

    private LowestCommonAncestorBST solution;

    @BeforeEach
    void setUp() {
        solution = new LowestCommonAncestorBST();
    }

    @Test
    @DisplayName("Example 1: root=[6,2,8,0,4,7,9,null,null,3,5], p=2, q=8 -> 6")
    void example1() {
        TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.find(root, 2);
        TreeNode q = TreeNode.find(root, 8);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertNotNull(result);
        assertEquals(6, result.val);
    }

    @Test
    @DisplayName("Example 2: root=[6,2,8,0,4,7,9,null,null,3,5], p=2, q=4 -> 2")
    void example2() {
        TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.find(root, 2);
        TreeNode q = TreeNode.find(root, 4);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertNotNull(result);
        assertEquals(2, result.val);
    }

    @Test
    @DisplayName("Example 3: root=[2,1], p=2, q=1 -> 2")
    void example3() {
        TreeNode root = TreeNode.of(2, 1);
        TreeNode p = TreeNode.find(root, 2);
        TreeNode q = TreeNode.find(root, 1);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertNotNull(result);
        assertEquals(2, result.val);
    }

    @Test
    @DisplayName("Both in right subtree: p=7, q=9 -> 8")
    void bothInRightSubtree() {
        TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.find(root, 7);
        TreeNode q = TreeNode.find(root, 9);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertNotNull(result);
        assertEquals(8, result.val);
    }

    @Test
    @DisplayName("Leaf nodes in left subtree: p=3, q=5 -> 4")
    void leafNodesLeftSubtree() {
        TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.find(root, 3);
        TreeNode q = TreeNode.find(root, 5);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertNotNull(result);
        assertEquals(4, result.val);
    }

    @Test
    @DisplayName("Nodes across subtrees: p=0, q=5 -> 2")
    void nodesAcrossSubtrees() {
        TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.find(root, 0);
        TreeNode q = TreeNode.find(root, 5);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertNotNull(result);
        assertEquals(2, result.val);
    }

    @Test
    @DisplayName("Root is LCA: p=0, q=9 -> 6")
    void rootIsLCA() {
        TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.find(root, 0);
        TreeNode q = TreeNode.find(root, 9);
        TreeNode result = solution.lowestCommonAncestor(root, p, q);
        assertNotNull(result);
        assertEquals(6, result.val);
    }
}
