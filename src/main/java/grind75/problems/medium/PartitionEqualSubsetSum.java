package grind75.problems.medium;

/**
 * LeetCode #416 - Partition Equal Subset Sum
 *
 * Difficulty: Medium
 * Category:   Array, Dynamic Programming
 * Link:       https://leetcode.com/problems/partition-equal-subset-sum/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given an integer array nums, return true if you can partition the array into
 * two subsets such that the sum of the elements in both subsets is equal or
 * false otherwise.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  nums = [1,5,11,5]
 * Output: true
 * Explanation: The array can be partitioned as [1, 5, 5] and [11].
 *
 * Input:  nums = [1,2,3,5]
 * Output: false
 * Explanation: The array cannot be partitioned into equal sum subsets.
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= nums.length <= 200
 * - 1 <= nums[i] <= 100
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
public class PartitionEqualSubsetSum {

    public boolean canPartition(int[] nums) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        PartitionEqualSubsetSum solution = new PartitionEqualSubsetSum();
        boolean result = solution.canPartition(new int[]{1, 5, 11, 5});
        System.out.println("Input:    nums = [1,5,11,5]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: true");
    }
}
