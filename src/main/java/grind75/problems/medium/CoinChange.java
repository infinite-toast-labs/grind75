package grind75.problems.medium;

/**
 * LeetCode #322 - Coin Change
 *
 * Difficulty: Medium
 * Category:   Array, Dynamic Programming, BFS
 * Link:       https://leetcode.com/problems/coin-change/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * You are given an integer array coins representing coins of different
 * denominations and an integer amount representing a total amount of money.
 *
 * Return the fewest number of coins that you need to make up that amount.
 * If that amount of money cannot be made up by any combination of the coins,
 * return -1.
 *
 * You may assume that you have an infinite number of each kind of coin.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  coins = [1,5,10], amount = 12
 * Output: 3
 * Explanation: 12 = 10 + 1 + 1
 *
 * Input:  coins = [2], amount = 3
 * Output: -1
 *
 * Input:  coins = [1], amount = 0
 * Output: 0
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= coins.length <= 12
 * - 1 <= coins[i] <= 2^31 - 1
 * - 0 <= amount <= 10^4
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
public class CoinChange {

    public int coinChange(int[] coins, int amount) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        CoinChange solution = new CoinChange();
        int result = solution.coinChange(new int[]{1, 5, 10}, 12);
        System.out.println("Input:    coins = [1,5,10], amount = 12");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 3");
    }
}
