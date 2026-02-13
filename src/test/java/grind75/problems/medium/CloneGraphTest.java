package grind75.problems.medium;

import grind75.common.Node;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Graph")
@Tag("BFS")
@Tag("DFS")
@Tag("HashTable")
@DisplayName("LeetCode #133 - Clone Graph")
class CloneGraphTest {

    private CloneGraph solution;

    @BeforeEach
    void setUp() {
        solution = new CloneGraph();
    }

    @Test
    @DisplayName("Example 1: adjList=[[2,4],[1,3],[2,4],[1,3]] → deep copy of 4-node graph")
    void example1() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        node1.neighbors.addAll(Arrays.asList(node2, node4));
        node2.neighbors.addAll(Arrays.asList(node1, node3));
        node3.neighbors.addAll(Arrays.asList(node2, node4));
        node4.neighbors.addAll(Arrays.asList(node1, node3));

        Node cloned = solution.cloneGraph(node1);
        assertNotNull(cloned);
        assertNotSame(node1, cloned);
        assertEquals(1, cloned.val);
        assertEquals(2, cloned.neighbors.size());
    }

    @Test
    @DisplayName("Example 2: adjList=[[]] → single node with no neighbors")
    void example2() {
        Node node1 = new Node(1);

        Node cloned = solution.cloneGraph(node1);
        assertNotNull(cloned);
        assertNotSame(node1, cloned);
        assertEquals(1, cloned.val);
        assertTrue(cloned.neighbors.isEmpty());
    }

    @Test
    @DisplayName("Example 3: adjList=[] → null (empty graph)")
    void example3() {
        Node cloned = solution.cloneGraph(null);
        assertNull(cloned);
    }

    @Test
    @DisplayName("Two connected nodes: adjList=[[2],[1]] → deep copy")
    void twoNodes() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        node1.neighbors.add(node2);
        node2.neighbors.add(node1);

        Node cloned = solution.cloneGraph(node1);
        assertNotNull(cloned);
        assertNotSame(node1, cloned);
        assertEquals(1, cloned.val);
        assertEquals(1, cloned.neighbors.size());
        Node clonedNeighbor = cloned.neighbors.get(0);
        assertNotSame(node2, clonedNeighbor);
        assertEquals(2, clonedNeighbor.val);
    }

    @Test
    @DisplayName("Verify deep copy: cloned nodes are different objects")
    void verifyDeepCopy() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        node1.neighbors.addAll(Arrays.asList(node2, node3));
        node2.neighbors.add(node1);
        node3.neighbors.add(node1);

        Node cloned = solution.cloneGraph(node1);
        assertNotNull(cloned);

        // Collect all original and cloned nodes
        Set<Node> originalNodes = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();
        queue.add(node1);
        while (!queue.isEmpty()) {
            Node n = queue.poll();
            if (originalNodes.add(n)) {
                queue.addAll(n.neighbors);
            }
        }

        Set<Node> clonedNodes = new HashSet<>();
        queue.add(cloned);
        while (!queue.isEmpty()) {
            Node n = queue.poll();
            if (clonedNodes.add(n)) {
                queue.addAll(n.neighbors);
            }
        }

        assertEquals(originalNodes.size(), clonedNodes.size());
        for (Node cn : clonedNodes) {
            assertFalse(originalNodes.contains(cn), "Cloned node should not be same object as original");
        }
    }

    @Test
    @DisplayName("Triangle graph: 3 nodes all connected → deep copy preserves structure")
    void triangleGraph() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        node1.neighbors.addAll(Arrays.asList(node2, node3));
        node2.neighbors.addAll(Arrays.asList(node1, node3));
        node3.neighbors.addAll(Arrays.asList(node1, node2));

        Node cloned = solution.cloneGraph(node1);
        assertNotNull(cloned);
        assertEquals(2, cloned.neighbors.size());
    }
}
