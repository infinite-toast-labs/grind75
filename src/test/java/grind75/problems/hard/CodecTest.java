package grind75.problems.hard;

import grind75.common.TreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Tree")
@Tag("String")
@Tag("BFS")
@Tag("DFS")
@Tag("Design")
@DisplayName("LeetCode #297 - Serialize and Deserialize Binary Tree")
class CodecTest {

    private Codec codec;

    @BeforeEach
    void setUp() {
        codec = new Codec();
    }

    @Test
    @DisplayName("Example 1: round-trip [1,2,3,null,null,4,5]")
    void example1() {
        TreeNode root = TreeNode.of(1, 2, 3, null, null, 4, 5);
        String serialized = codec.serialize(root);
        TreeNode result = codec.deserialize(serialized);
        assertEquals(1, result.val);
        assertEquals(2, result.left.val);
        assertEquals(3, result.right.val);
        assertNull(result.left.left);
        assertNull(result.left.right);
        assertEquals(4, result.right.left.val);
        assertEquals(5, result.right.right.val);
    }

    @Test
    @DisplayName("Example 2: round-trip empty tree")
    void example2() {
        TreeNode root = null;
        String serialized = codec.serialize(root);
        TreeNode result = codec.deserialize(serialized);
        assertNull(result);
    }

    @Test
    @DisplayName("Single node: round-trip [1]")
    void singleNode() {
        TreeNode root = TreeNode.of(1);
        String serialized = codec.serialize(root);
        TreeNode result = codec.deserialize(serialized);
        assertEquals(1, result.val);
        assertNull(result.left);
        assertNull(result.right);
    }

    @Test
    @DisplayName("Left-skewed tree: round-trip [1,2,null,3]")
    void leftSkewed() {
        TreeNode root = TreeNode.of(1, 2, null, 3);
        String serialized = codec.serialize(root);
        TreeNode result = codec.deserialize(serialized);
        assertEquals(1, result.val);
        assertEquals(2, result.left.val);
        assertNull(result.right);
        assertEquals(3, result.left.left.val);
    }

    @Test
    @DisplayName("Right-skewed tree: round-trip [1,null,2,null,3]")
    void rightSkewed() {
        TreeNode root = TreeNode.of(1, null, 2, null, 3);
        String serialized = codec.serialize(root);
        TreeNode result = codec.deserialize(serialized);
        assertEquals(1, result.val);
        assertNull(result.left);
        assertEquals(2, result.right.val);
        assertNull(result.right.left);
        assertEquals(3, result.right.right.val);
    }

    @Test
    @DisplayName("Negative values: round-trip [-1,0,-3]")
    void negativeValues() {
        TreeNode root = TreeNode.of(-1, 0, -3);
        String serialized = codec.serialize(root);
        TreeNode result = codec.deserialize(serialized);
        assertEquals(-1, result.val);
        assertEquals(0, result.left.val);
        assertEquals(-3, result.right.val);
    }
}
