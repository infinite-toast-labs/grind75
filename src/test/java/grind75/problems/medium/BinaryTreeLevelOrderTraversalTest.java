package grind75.problems.medium;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("BFS")
@DisplayName("LeetCode #102 - Binary Tree Level Order Traversal")
class BinaryTreeLevelOrderTraversalTest {

    private BinaryTreeLevelOrderTraversal solution;

    @BeforeEach
    void setUp() {
        solution = new BinaryTreeLevelOrderTraversal();
    }

    @Test
    @DisplayName("Example 1: root=[3,9,20,null,null,15,7] → [[3],[9,20],[15,7]]")
    void example1() {
        TreeNode root = TreeNode.of(3, 9, 20, null, null, 15, 7);
        List<List<Integer>> result = solution.levelOrder(root);
        assertEquals(List.of(
                List.of(3),
                List.of(9, 20),
                List.of(15, 7)
        ), result);
    }

    @Test
    @DisplayName("Example 2: root=[1] → [[1]]")
    void example2() {
        TreeNode root = TreeNode.of(1);
        List<List<Integer>> result = solution.levelOrder(root);
        assertEquals(List.of(List.of(1)), result);
    }

    @Test
    @DisplayName("Example 3: root=[] → []")
    void example3() {
        List<List<Integer>> result = solution.levelOrder(null);
        assertEquals(Collections.emptyList(), result);
    }

    @Test
    @DisplayName("Left-skewed tree: root=[1,2,null,3] → [[1],[2],[3]]")
    void leftSkewed() {
        TreeNode root = TreeNode.of(1, 2, null, 3);
        List<List<Integer>> result = solution.levelOrder(root);
        assertEquals(List.of(
                List.of(1),
                List.of(2),
                List.of(3)
        ), result);
    }

    @Test
    @DisplayName("Right-skewed tree: root=[1,null,2,null,3] → [[1],[2],[3]]")
    void rightSkewed() {
        TreeNode root = TreeNode.of(1, null, 2, null, 3);
        List<List<Integer>> result = solution.levelOrder(root);
        assertEquals(List.of(
                List.of(1),
                List.of(2),
                List.of(3)
        ), result);
    }

    @Test
    @DisplayName("Complete binary tree: root=[1,2,3,4,5,6,7] → [[1],[2,3],[4,5,6,7]]")
    void completeBinaryTree() {
        TreeNode root = TreeNode.of(1, 2, 3, 4, 5, 6, 7);
        List<List<Integer>> result = solution.levelOrder(root);
        assertEquals(List.of(
                List.of(1),
                List.of(2, 3),
                List.of(4, 5, 6, 7)
        ), result);
    }
}
