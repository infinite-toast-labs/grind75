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
@DisplayName("LeetCode #230 - Kth Smallest Element in a BST")
class KthSmallestElementInBSTTest {

    private KthSmallestElementInBST solution;

    @BeforeEach
    void setUp() {
        solution = new KthSmallestElementInBST();
    }

    @Test
    @DisplayName("Example 1: root=[3,1,4,null,2], k=1 → 1")
    void example1() {
        TreeNode root = TreeNode.of(3, 1, 4, null, 2);
        assertEquals(1, solution.kthSmallest(root, 1));
    }

    @Test
    @DisplayName("Example 2: root=[5,3,6,2,4,null,null,1], k=3 → 3")
    void example2() {
        TreeNode root = TreeNode.of(5, 3, 6, 2, 4, null, null, 1);
        assertEquals(3, solution.kthSmallest(root, 3));
    }

    @Test
    @DisplayName("Single node: root=[1], k=1 → 1")
    void singleNode() {
        TreeNode root = TreeNode.of(1);
        assertEquals(1, solution.kthSmallest(root, 1));
    }

    @Test
    @DisplayName("k equals tree size (largest element): root=[3,1,4,null,2], k=4 → 4")
    void kEqualsSize() {
        TreeNode root = TreeNode.of(3, 1, 4, null, 2);
        assertEquals(4, solution.kthSmallest(root, 4));
    }

    @Test
    @DisplayName("Left-skewed BST: root=[3,2,null,1], k=2 → 2")
    void leftSkewed() {
        TreeNode root = TreeNode.of(3, 2, null, 1);
        assertEquals(2, solution.kthSmallest(root, 2));
    }

    @Test
    @DisplayName("Right-skewed BST: root=[1,null,2,null,3], k=3 → 3")
    void rightSkewed() {
        TreeNode root = TreeNode.of(1, null, 2, null, 3);
        assertEquals(3, solution.kthSmallest(root, 3));
    }

    @Test
    @DisplayName("Middle element: root=[2,1,3], k=2 → 2")
    void middleElement() {
        TreeNode root = TreeNode.of(2, 1, 3);
        assertEquals(2, solution.kthSmallest(root, 2));
    }
}
