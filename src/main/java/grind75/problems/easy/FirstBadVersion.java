package grind75.problems.easy;

/**
 * LeetCode #278 - First Bad Version
 *
 * Difficulty: Easy
 * Category:   Binary Search
 * Link:       https://leetcode.com/problems/first-bad-version/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * You are a product manager and currently leading a team to develop a new
 * product. Unfortunately, the latest version of your product fails the quality
 * check. Since each version is developed based on the previous version, all
 * the versions after a bad version are also bad.
 *
 * Suppose you have n versions [1, 2, ..., n] and you want to find out the
 * first bad one, which causes all the following ones to be bad.
 *
 * You are given an API bool isBadVersion(version) which returns whether
 * version is bad. Implement a function to find the first bad version. You
 * should minimize the number of calls to the API.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  n = 5, bad = 4
 * Output: 4
 * Explanation: call isBadVersion(3) -> false
 *              call isBadVersion(5) -> true
 *              call isBadVersion(4) -> true
 *              Then 4 is the first bad version.
 *
 * Input:  n = 1, bad = 1
 * Output: 1
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= bad <= n <= 2^31 - 1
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
public class FirstBadVersion {

    private int badVersion;

    public void setBadVersion(int bad) {
        this.badVersion = bad;
    }

    public boolean isBadVersion(int version) {
        return version >= badVersion;
    }

    public int firstBadVersion(int n) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        FirstBadVersion solution = new FirstBadVersion();
        solution.setBadVersion(4);
        int result = solution.firstBadVersion(5);
        System.out.println("Input:    n = 5, bad = 4");
        System.out.println("Output:   " + result);
        System.out.println("Expected: 4");
    }
}
