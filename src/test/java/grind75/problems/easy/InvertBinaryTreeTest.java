package grind75.problems.easy;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("BFS")
@Tag("DFS")
@DisplayName("LeetCode #226 - Invert Binary Tree")
class InvertBinaryTreeTest {

    private InvertBinaryTree solution;

    @BeforeEach
    void setUp() {
        solution = new InvertBinaryTree();
    }

    @Test
    @DisplayName("Example 1: [4,2,7,1,3,6,9] -> [4,7,2,9,6,3,1]")
    void example1() {
        TreeNode root = TreeNode.of(4, 2, 7, 1, 3, 6, 9);
        TreeNode result = solution.invertTree(root);
        assertNotNull(result);
        assertEquals(4, result.val);
        assertEquals(7, result.left.val);
        assertEquals(2, result.right.val);
        assertEquals(9, result.left.left.val);
        assertEquals(6, result.left.right.val);
        assertEquals(3, result.right.left.val);
        assertEquals(1, result.right.right.val);
    }

    @Test
    @DisplayName("Example 2: [2,1,3] -> [2,3,1]")
    void example2() {
        TreeNode root = TreeNode.of(2, 1, 3);
        TreeNode result = solution.invertTree(root);
        assertNotNull(result);
        assertEquals(2, result.val);
        assertEquals(3, result.left.val);
        assertEquals(1, result.right.val);
    }

    @Test
    @DisplayName("Example 3: [] -> []")
    void example3() {
        TreeNode result = solution.invertTree(null);
        assertNull(result);
    }

    @Test
    @DisplayName("Single node: [1] -> [1]")
    void singleNode() {
        TreeNode root = TreeNode.of(1);
        TreeNode result = solution.invertTree(root);
        assertNotNull(result);
        assertEquals(1, result.val);
        assertNull(result.left);
        assertNull(result.right);
    }

    @Test
    @DisplayName("Left-skewed: [1,2,null,3] -> [1,null,2,null,3]")
    void leftSkewed() {
        TreeNode root = TreeNode.of(1, 2, null, 3);
        TreeNode result = solution.invertTree(root);
        assertNotNull(result);
        assertEquals(1, result.val);
        assertNull(result.left);
        assertNotNull(result.right);
        assertEquals(2, result.right.val);
        assertNull(result.right.left);
        assertEquals(3, result.right.right.val);
    }

    @Test
    @DisplayName("Right-skewed: [1,null,2,null,3] -> [1,2,null,3]")
    void rightSkewed() {
        TreeNode root = TreeNode.of(1, null, 2, null, 3);
        TreeNode result = solution.invertTree(root);
        assertNotNull(result);
        assertEquals(1, result.val);
        assertNotNull(result.left);
        assertEquals(2, result.left.val);
        assertEquals(3, result.left.left.val);
        assertNull(result.left.right);
        assertNull(result.right);
    }
}
