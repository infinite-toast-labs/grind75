package grind75.problems.medium;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("BST")
@Tag("DFS")
@DisplayName("LeetCode #98 - Validate Binary Search Tree")
class ValidateBinarySearchTreeTest {

    private ValidateBinarySearchTree solution;

    @BeforeEach
    void setUp() {
        solution = new ValidateBinarySearchTree();
    }

    @Test
    @DisplayName("Example 1: root=[2,1,3] → true")
    void example1() {
        TreeNode root = TreeNode.of(2, 1, 3);
        assertTrue(solution.isValidBST(root));
    }

    @Test
    @DisplayName("Example 2: root=[5,1,4,null,null,3,6] → false")
    void example2() {
        TreeNode root = TreeNode.of(5, 1, 4, null, null, 3, 6);
        assertFalse(solution.isValidBST(root));
    }

    @Test
    @DisplayName("Single node: root=[1] → true")
    void singleNode() {
        TreeNode root = TreeNode.of(1);
        assertTrue(solution.isValidBST(root));
    }

    @Test
    @DisplayName("Left child equals root: root=[1,1] → false")
    void leftChildEqualsRoot() {
        TreeNode root = TreeNode.of(1, 1);
        assertFalse(solution.isValidBST(root));
    }

    @Test
    @DisplayName("Valid BST with deeper levels: root=[4,2,6,1,3,5,7] → true")
    void validDeepBST() {
        TreeNode root = TreeNode.of(4, 2, 6, 1, 3, 5, 7);
        assertTrue(solution.isValidBST(root));
    }

    @Test
    @DisplayName("Invalid: grandchild violates root constraint: root=[5,4,6,null,null,3,7] → false")
    void grandchildViolation() {
        TreeNode root = TreeNode.of(5, 4, 6, null, null, 3, 7);
        assertFalse(solution.isValidBST(root));
    }

    @Test
    @DisplayName("Large values at boundaries: root=[Integer.MAX_VALUE] → true")
    void largeValues() {
        TreeNode root = new TreeNode(Integer.MAX_VALUE);
        assertTrue(solution.isValidBST(root));
    }
}
