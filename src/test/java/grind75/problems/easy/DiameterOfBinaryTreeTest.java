package grind75.problems.easy;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("DFS")
@DisplayName("LeetCode #543 - Diameter of Binary Tree")
class DiameterOfBinaryTreeTest {

    private DiameterOfBinaryTree solution;

    @BeforeEach
    void setUp() {
        solution = new DiameterOfBinaryTree();
    }

    @Test
    @DisplayName("Example 1: root=[1,2,3,4,5] → 3")
    void example1() {
        TreeNode root = TreeNode.of(1, 2, 3, 4, 5);
        assertEquals(3, solution.diameterOfBinaryTree(root));
    }

    @Test
    @DisplayName("Example 2: root=[1,2] → 1")
    void example2() {
        TreeNode root = TreeNode.of(1, 2);
        assertEquals(1, solution.diameterOfBinaryTree(root));
    }

    @Test
    @DisplayName("Single node: root=[1] → 0")
    void singleNode() {
        TreeNode root = TreeNode.of(1);
        assertEquals(0, solution.diameterOfBinaryTree(root));
    }

    @Test
    @DisplayName("Left skewed: root=[1,2,null,3,null,4] → 3")
    void leftSkewed() {
        TreeNode root = TreeNode.of(1, 2, null, 3, null, 4);
        assertEquals(3, solution.diameterOfBinaryTree(root));
    }

    @Test
    @DisplayName("Balanced tree: root=[1,2,3,4,5,6,7] → 4")
    void balancedTree() {
        TreeNode root = TreeNode.of(1, 2, 3, 4, 5, 6, 7);
        assertEquals(4, solution.diameterOfBinaryTree(root));
    }

    @Test
    @DisplayName("Diameter not through root: root=[4,2,null,1,3,null,null,null,null] with deeper subtree")
    void diameterNotThroughRoot() {
        // Tree:     1
        //          / \
        //         2   3
        //        / \
        //       4   5
        //      /     \
        //     6       7
        // Diameter: 6->4->2->5->7 = 4 edges, does not pass through root
        TreeNode root = TreeNode.of(1, 2, 3, 4, 5, null, null, 6, null, null, 7);
        assertEquals(4, solution.diameterOfBinaryTree(root));
    }
}
