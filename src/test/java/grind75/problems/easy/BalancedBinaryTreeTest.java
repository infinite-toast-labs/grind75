package grind75.problems.easy;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("DFS")
@DisplayName("LeetCode #110 - Balanced Binary Tree")
class BalancedBinaryTreeTest {

    private BalancedBinaryTree solution;

    @BeforeEach
    void setUp() {
        solution = new BalancedBinaryTree();
    }

    @Test
    @DisplayName("Example 1: [3,9,20,null,null,15,7] -> true")
    void example1() {
        TreeNode root = TreeNode.of(3, 9, 20, null, null, 15, 7);
        assertTrue(solution.isBalanced(root));
    }

    @Test
    @DisplayName("Example 2: [1,2,2,3,3,null,null,4,4] -> false")
    void example2() {
        TreeNode root = TreeNode.of(1, 2, 2, 3, 3, null, null, 4, 4);
        assertFalse(solution.isBalanced(root));
    }

    @Test
    @DisplayName("Example 3: [] -> true")
    void example3() {
        assertTrue(solution.isBalanced(null));
    }

    @Test
    @DisplayName("Single node: [1] -> true")
    void singleNode() {
        TreeNode root = TreeNode.of(1);
        assertTrue(solution.isBalanced(root));
    }

    @Test
    @DisplayName("Perfect tree: [1,2,3,4,5,6,7] -> true")
    void perfectTree() {
        TreeNode root = TreeNode.of(1, 2, 3, 4, 5, 6, 7);
        assertTrue(solution.isBalanced(root));
    }

    @Test
    @DisplayName("Left-skewed: [1,2,null,3] -> false")
    void leftSkewed() {
        TreeNode root = TreeNode.of(1, 2, null, 3);
        assertFalse(solution.isBalanced(root));
    }

    @Test
    @DisplayName("One child each side with depth diff 1: [1,2,3,4] -> true")
    void depthDiffOne() {
        TreeNode root = TreeNode.of(1, 2, 3, 4);
        assertTrue(solution.isBalanced(root));
    }
}
