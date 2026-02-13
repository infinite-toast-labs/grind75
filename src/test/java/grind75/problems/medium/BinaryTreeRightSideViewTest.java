package grind75.problems.medium;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("BFS")
@Tag("DFS")
@DisplayName("LeetCode #199 - Binary Tree Right Side View")
class BinaryTreeRightSideViewTest {

    private BinaryTreeRightSideView solution;

    @BeforeEach
    void setUp() {
        solution = new BinaryTreeRightSideView();
    }

    @Test
    @DisplayName("Example 1: [1,2,3,null,5,null,4] → [1,3,4]")
    void example1() {
        TreeNode root = TreeNode.of(1, 2, 3, null, 5, null, 4);
        assertEquals(List.of(1, 3, 4), solution.rightSideView(root));
    }

    @Test
    @DisplayName("Example 2: [1,2,3,4,null,null,null,5] → [1,3,4,5]")
    void example2() {
        TreeNode root = TreeNode.of(1, 2, 3, 4, null, null, null, 5);
        assertEquals(List.of(1, 3, 4, 5), solution.rightSideView(root));
    }

    @Test
    @DisplayName("Example 3: [1,null,3] → [1,3]")
    void example3() {
        TreeNode root = TreeNode.of(1, null, 3);
        assertEquals(List.of(1, 3), solution.rightSideView(root));
    }

    @Test
    @DisplayName("Empty tree: [] → []")
    void emptyTree() {
        assertEquals(List.of(), solution.rightSideView(null));
    }

    @Test
    @DisplayName("Single node: [1] → [1]")
    void singleNode() {
        TreeNode root = TreeNode.of(1);
        assertEquals(List.of(1), solution.rightSideView(root));
    }

    @Test
    @DisplayName("Left-skewed tree: [1,2,null,3] → [1,2,3]")
    void leftSkewed() {
        TreeNode root = TreeNode.of(1, 2, null, 3);
        assertEquals(List.of(1, 2, 3), solution.rightSideView(root));
    }
}
