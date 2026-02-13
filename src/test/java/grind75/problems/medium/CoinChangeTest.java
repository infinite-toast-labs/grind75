package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("DynamicProgramming")
@Tag("BFS")
@DisplayName("LeetCode #322 - Coin Change")
class CoinChangeTest {

    private CoinChange solution;

    @BeforeEach
    void setUp() {
        solution = new CoinChange();
    }

    @Test
    @DisplayName("Example 1: coins=[1,5,10], amount=12 → 3")
    void example1() {
        assertEquals(3, solution.coinChange(new int[]{1, 5, 10}, 12));
    }

    @Test
    @DisplayName("Example 2: coins=[2], amount=3 → -1")
    void example2() {
        assertEquals(-1, solution.coinChange(new int[]{2}, 3));
    }

    @Test
    @DisplayName("Example 3: coins=[1], amount=0 → 0")
    void example3() {
        assertEquals(0, solution.coinChange(new int[]{1}, 0));
    }

    @Test
    @DisplayName("Standard case: coins=[1,2,5], amount=11 → 3")
    void standardCase() {
        assertEquals(3, solution.coinChange(new int[]{1, 2, 5}, 11));
    }

    @Test
    @DisplayName("Single coin exact: coins=[5], amount=5 → 1")
    void singleCoinExact() {
        assertEquals(1, solution.coinChange(new int[]{5}, 5));
    }

    @Test
    @DisplayName("Large amount: coins=[1,2,5], amount=100 → 20")
    void largeAmount() {
        assertEquals(20, solution.coinChange(new int[]{1, 2, 5}, 100));
    }

    @Test
    @DisplayName("Greedy fails: coins=[1,3,4], amount=6 → 2")
    void greedyFails() {
        assertEquals(2, solution.coinChange(new int[]{1, 3, 4}, 6));
    }
}
