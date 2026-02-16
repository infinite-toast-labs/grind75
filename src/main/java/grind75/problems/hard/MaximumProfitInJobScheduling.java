package grind75.problems.hard;

/**
 * LeetCode #1235 - Maximum Profit in Job Scheduling
 *
 * Difficulty: Hard
 * Category:   Array, Binary Search, Dynamic Programming, Sorting
 * Link:       https://leetcode.com/problems/maximum-profit-in-job-scheduling/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * We have n jobs, where every job is scheduled to be done from startTime[i] to
 * endTime[i], obtaining a profit of profit[i].
 *
 * You're given the startTime, endTime and profit arrays. Return the maximum
 * profit you can take such that there are no two jobs in the subset with
 * overlapping time range.
 *
 * If you choose a job that ends at time X you will be able to start another
 * job that starts at time X.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  startTime = [1,2,3,3], endTime = [3,4,5,6], profit = [50,10,40,70]
 * Output: 120
 * Explanation: The subset chosen is the first and fourth job.
 * Time range [1-3]+[3-6], we get profit of 50 + 70 = 120.
 *
 * Input:  startTime = [1,2,3,4,6], endTime = [3,5,10,6,9], profit = [20,20,100,70,60]
 * Output: 150
 * Explanation: The subset chosen is the first, fourth and fifth job.
 * Time range [1-3]+[4-6]+[6-9], we get profit of 20 + 70 + 60 = 150.
 *
 * Input:  startTime = [1,1,1], endTime = [2,3,4], profit = [5,6,4]
 * Output: 6
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= startTime.length == endTime.length == profit.length <= 5 * 10^4
 * - 1 <= startTime[i] < endTime[i] <= 10^9
 * - 1 <= profit[i] <= 10^4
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
public class MaximumProfitInJobScheduling {

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        MaximumProfitInJobScheduling solution = new MaximumProfitInJobScheduling();
        int result = solution.jobScheduling(
                new int[]{1, 2, 3, 3},
                new int[]{3, 4, 5, 6},
                new int[]{50, 10, 40, 70});
        System.out.println("Input:    startTime = [1,2,3,3], endTime = [3,4,5,6], profit = [50,10,40,70]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 120");
    }
}
