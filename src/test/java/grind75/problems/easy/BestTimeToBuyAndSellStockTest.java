package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("DynamicProgramming")
@DisplayName("LeetCode #121 - Best Time to Buy and Sell Stock")
class BestTimeToBuyAndSellStockTest {

    private BestTimeToBuyAndSellStock solution;

    @BeforeEach
    void setUp() {
        solution = new BestTimeToBuyAndSellStock();
    }

    @Test
    @DisplayName("Example 1: prices=[7,1,5,3,6,4] -> 5")
    void example1() {
        assertEquals(5, solution.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
    }

    @Test
    @DisplayName("Example 2: prices=[7,6,4,3,1] -> 0")
    void example2() {
        assertEquals(0, solution.maxProfit(new int[]{7, 6, 4, 3, 1}));
    }

    @Test
    @DisplayName("Single element: prices=[5] -> 0")
    void singleElement() {
        assertEquals(0, solution.maxProfit(new int[]{5}));
    }

    @Test
    @DisplayName("Two elements profit: prices=[1,5] -> 4")
    void twoElementsProfit() {
        assertEquals(4, solution.maxProfit(new int[]{1, 5}));
    }

    @Test
    @DisplayName("Two elements no profit: prices=[5,1] -> 0")
    void twoElementsNoProfit() {
        assertEquals(0, solution.maxProfit(new int[]{5, 1}));
    }

    @Test
    @DisplayName("All same prices: prices=[3,3,3,3] -> 0")
    void allSamePrices() {
        assertEquals(0, solution.maxProfit(new int[]{3, 3, 3, 3}));
    }

    @Test
    @DisplayName("Best buy at start: prices=[1,2,3,4,5] -> 4")
    void increasingPrices() {
        assertEquals(4, solution.maxProfit(new int[]{1, 2, 3, 4, 5}));
    }
}
