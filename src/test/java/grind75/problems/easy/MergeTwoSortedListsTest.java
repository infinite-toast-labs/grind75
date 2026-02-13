package grind75.problems.easy;

import grind75.common.ListNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("LinkedList")
@Tag("Recursion")
@DisplayName("LeetCode #21 - Merge Two Sorted Lists")
class MergeTwoSortedListsTest {

    private MergeTwoSortedLists solution;

    @BeforeEach
    void setUp() {
        solution = new MergeTwoSortedLists();
    }

    @Test
    @DisplayName("Example 1: [1,2,4] + [1,3,4] -> [1,1,2,3,4,4]")
    void example1() {
        ListNode list1 = ListNode.of(1, 2, 4);
        ListNode list2 = ListNode.of(1, 3, 4);
        ListNode result = solution.mergeTwoLists(list1, list2);
        assertArrayEquals(new int[]{1, 1, 2, 3, 4, 4}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Example 2: [] + [] -> []")
    void example2() {
        ListNode result = solution.mergeTwoLists(null, null);
        assertArrayEquals(new int[]{}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Example 3: [] + [0] -> [0]")
    void example3() {
        ListNode result = solution.mergeTwoLists(null, ListNode.of(0));
        assertArrayEquals(new int[]{0}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("First list empty: [] + [1,2,3] -> [1,2,3]")
    void firstListEmpty() {
        ListNode result = solution.mergeTwoLists(null, ListNode.of(1, 2, 3));
        assertArrayEquals(new int[]{1, 2, 3}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Second list empty: [1,2,3] + [] -> [1,2,3]")
    void secondListEmpty() {
        ListNode result = solution.mergeTwoLists(ListNode.of(1, 2, 3), null);
        assertArrayEquals(new int[]{1, 2, 3}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Single elements: [1] + [2] -> [1,2]")
    void singleElements() {
        ListNode list1 = ListNode.of(1);
        ListNode list2 = ListNode.of(2);
        ListNode result = solution.mergeTwoLists(list1, list2);
        assertArrayEquals(new int[]{1, 2}, ListNode.toArray(result));
    }

    @Test
    @DisplayName("Negative values: [-3,-1,0] + [-2,1,4] -> [-3,-2,-1,0,1,4]")
    void negativeValues() {
        ListNode list1 = ListNode.of(-3, -1, 0);
        ListNode list2 = ListNode.of(-2, 1, 4);
        ListNode result = solution.mergeTwoLists(list1, list2);
        assertArrayEquals(new int[]{-3, -2, -1, 0, 1, 4}, ListNode.toArray(result));
    }
}
