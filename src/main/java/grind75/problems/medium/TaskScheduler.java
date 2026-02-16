package grind75.problems.medium;

/**
 * LeetCode #621 - Task Scheduler
 *
 * Difficulty: Medium
 * Category:   Array, Hash Table, Greedy, Sorting, Heap
 * Link:       https://leetcode.com/problems/task-scheduler/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * You are given an array of CPU tasks, each represented by letters A to Z, and
 * a cooling interval n. Each cycle or interval allows the completion of one
 * task. Tasks can be completed in any order, but there's a constraint: identical
 * tasks must be separated by at least n intervals due to cooling time.
 *
 * Return the minimum number of intervals the CPU will take to finish all the
 * given tasks.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  tasks = ['A','A','A','B','B','B'], n = 2
 * Output: 8
 * Explanation: A possible sequence is: A -> B -> idle -> A -> B -> idle -> A -> B.
 *
 * Input:  tasks = ['A','C','A','B','D','B'], n = 1
 * Output: 6
 * Explanation: A possible sequence is: A -> B -> A -> C -> B -> D.
 *
 * Input:  tasks = ['A','A','A','B','B','B'], n = 3
 * Output: 10
 * Explanation: A possible sequence is: A -> B -> idle -> idle -> A -> B -> idle -> idle -> A -> B.
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= tasks.length <= 10^4
 * - tasks[i] is an uppercase English letter.
 * - 0 <= n <= 100
 *
 * ─────────────────────────────────────────────
 * Notes:
 *
 * Intuition:
 *
 *
 * Approach:
 *
 *
 * Complexity:
 * - Time:
 * - Space:
 */
public class TaskScheduler {

    public int leastInterval(char[] tasks, int n) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        TaskScheduler solution = new TaskScheduler();
        int result = solution.leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2);
        System.out.println("Input:    tasks = ['A','A','A','B','B','B'], n = 2");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 8");
    }
}
