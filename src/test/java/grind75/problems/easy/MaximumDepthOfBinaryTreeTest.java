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
@DisplayName("LeetCode #104 - Maximum Depth of Binary Tree")
class MaximumDepthOfBinaryTreeTest {

    private MaximumDepthOfBinaryTree solution;

    @BeforeEach
    void setUp() {
        solution = new MaximumDepthOfBinaryTree();
    }

    @Test
    @DisplayName("Example 1: root=[3,9,20,null,null,15,7] → 3")
    void example1() {
        TreeNode root = TreeNode.of(3, 9, 20, null, null, 15, 7);
        assertEquals(3, solution.maxDepth(root));
    }

    @Test
    @DisplayName("Example 2: root=[1,null,2] → 2")
    void example2() {
        TreeNode root = TreeNode.of(1, null, 2);
        assertEquals(2, solution.maxDepth(root));
    }

    @Test
    @DisplayName("Empty tree: root=[] → 0")
    void emptyTree() {
        assertEquals(0, solution.maxDepth(null));
    }

    @Test
    @DisplayName("Single node: root=[1] → 1")
    void singleNode() {
        TreeNode root = TreeNode.of(1);
        assertEquals(1, solution.maxDepth(root));
    }

    @Test
    @DisplayName("Left skewed: root=[1,2,null,3] → 3")
    void leftSkewed() {
        TreeNode root = TreeNode.of(1, 2, null, 3);
        assertEquals(3, solution.maxDepth(root));
    }

    @Test
    @DisplayName("Balanced tree: root=[1,2,3,4,5,6,7] → 3")
    void balancedTree() {
        TreeNode root = TreeNode.of(1, 2, 3, 4, 5, 6, 7);
        assertEquals(3, solution.maxDepth(root));
    }

    @Test
    @DisplayName("Right skewed: root=[1,null,2,null,3,null,4] → 4")
    void rightSkewed() {
        TreeNode root = TreeNode.of(1, null, 2, null, 3, null, 4);
        assertEquals(4, solution.maxDepth(root));
    }
}
