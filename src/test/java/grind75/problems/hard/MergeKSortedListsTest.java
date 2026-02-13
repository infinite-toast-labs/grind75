package grind75.problems.hard;

import grind75.common.ListNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("LinkedList")
@Tag("DivideAndConquer")
@Tag("Heap")
@Tag("MergeSort")
@DisplayName("LeetCode #23 - Merge k Sorted Lists")
class MergeKSortedListsTest {

    private MergeKSortedLists solution;

    @BeforeEach
    void setUp() {
        solution = new MergeKSortedLists();
    }

    @Test
    @DisplayName("Example 1: [[1,4,5],[1,3,4],[2,6]] -> [1,1,2,3,4,4,5,6]")
    void example1() {
        ListNode[] lists = new ListNode[]{
                ListNode.of(1, 4, 5),
                ListNode.of(1, 3, 4),
                ListNode.of(2, 6)
        };
        ListNode result = solution.mergeKLists(lists);
        assertArrayEquals(new int[]{1, 1, 2, 3, 4, 4, 5, 6}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Example 2: [] -> []")
    void example2() {
        ListNode[] lists = new ListNode[]{};
        ListNode result = solution.mergeKLists(lists);
        assertArrayEquals(new int[]{}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Example 3: [[]] -> []")
    void example3() {
        ListNode[] lists = new ListNode[]{null};
        ListNode result = solution.mergeKLists(lists);
        assertArrayEquals(new int[]{}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Single list: [[1,2,3]] -> [1,2,3]")
    void singleList() {
        ListNode[] lists = new ListNode[]{ListNode.of(1, 2, 3)};
        ListNode result = solution.mergeKLists(lists);
        assertArrayEquals(new int[]{1, 2, 3}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Mixed empty and non-empty: [null,[1],null,[2,3]] -> [1,2,3]")
    void mixedEmptyAndNonEmpty() {
        ListNode[] lists = new ListNode[]{null, ListNode.of(1), null, ListNode.of(2, 3)};
        ListNode result = solution.mergeKLists(lists);
        assertArrayEquals(new int[]{1, 2, 3}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Negative values: [[-2,1],[-1,0],[0,2]] -> [-2,-1,0,0,1,2]")
    void negativeValues() {
        ListNode[] lists = new ListNode[]{
                ListNode.of(-2, 1),
                ListNode.of(-1, 0),
                ListNode.of(0, 2)
        };
        ListNode result = solution.mergeKLists(lists);
        assertArrayEquals(new int[]{-2, -1, 0, 0, 1, 2}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Single element lists: [[5],[3],[1],[4],[2]] -> [1,2,3,4,5]")
    void singleElementLists() {
        ListNode[] lists = new ListNode[]{
                ListNode.of(5),
                ListNode.of(3),
                ListNode.of(1),
                ListNode.of(4),
                ListNode.of(2)
        };
        ListNode result = solution.mergeKLists(lists);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, ListNode.toArray(result));
    }
}
