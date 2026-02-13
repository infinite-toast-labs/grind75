package grind75.problems.medium;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("Tree")
@Tag("HashTable")
@Tag("DivideAndConquer")
@DisplayName("LeetCode #105 - Construct Binary Tree from Preorder and Inorder Traversal")
class ConstructBinaryTreeFromPreorderAndInorderTest {

    private ConstructBinaryTreeFromPreorderAndInorder solution;

    @BeforeEach
    void setUp() {
        solution = new ConstructBinaryTreeFromPreorderAndInorder();
    }

    @Test
    @DisplayName("Example 1: preorder=[3,9,20,15,7], inorder=[9,3,15,20,7]")
    void example1() {
        TreeNode result = solution.buildTree(
                new int[]{3, 9, 20, 15, 7},
                new int[]{9, 3, 15, 20, 7}
        );
        assertNotNull(result);
        assertEquals(3, result.val);
        assertEquals(9, result.left.val);
        assertEquals(20, result.right.val);
        assertNull(result.left.left);
        assertNull(result.left.right);
        assertEquals(15, result.right.left.val);
        assertEquals(7, result.right.right.val);
    }

    @Test
    @DisplayName("Example 2: preorder=[-1], inorder=[-1]")
    void example2() {
        TreeNode result = solution.buildTree(new int[]{-1}, new int[]{-1});
        assertNotNull(result);
        assertEquals(-1, result.val);
        assertNull(result.left);
        assertNull(result.right);
    }

    @Test
    @DisplayName("Left-skewed tree: preorder=[1,2,3], inorder=[3,2,1]")
    void leftSkewed() {
        TreeNode result = solution.buildTree(new int[]{1, 2, 3}, new int[]{3, 2, 1});
        assertNotNull(result);
        assertEquals(1, result.val);
        assertEquals(2, result.left.val);
        assertEquals(3, result.left.left.val);
        assertNull(result.right);
    }

    @Test
    @DisplayName("Right-skewed tree: preorder=[1,2,3], inorder=[1,2,3]")
    void rightSkewed() {
        TreeNode result = solution.buildTree(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        assertNotNull(result);
        assertEquals(1, result.val);
        assertNull(result.left);
        assertEquals(2, result.right.val);
        assertEquals(3, result.right.right.val);
    }

    @Test
    @DisplayName("Two nodes: preorder=[1,2], inorder=[2,1]")
    void twoNodesLeft() {
        TreeNode result = solution.buildTree(new int[]{1, 2}, new int[]{2, 1});
        assertNotNull(result);
        assertEquals(1, result.val);
        assertEquals(2, result.left.val);
        assertNull(result.right);
    }

    @Test
    @DisplayName("Two nodes right: preorder=[1,2], inorder=[1,2]")
    void twoNodesRight() {
        TreeNode result = solution.buildTree(new int[]{1, 2}, new int[]{1, 2});
        assertNotNull(result);
        assertEquals(1, result.val);
        assertNull(result.left);
        assertEquals(2, result.right.val);
    }
}
