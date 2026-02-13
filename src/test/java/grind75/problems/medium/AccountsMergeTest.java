package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("Array")
@Tag("String")
@Tag("DFS")
@Tag("BFS")
@Tag("UnionFind")
@DisplayName("LeetCode #721 - Accounts Merge")
class AccountsMergeTest {

    private AccountsMerge solution;

    @BeforeEach
    void setUp() {
        solution = new AccountsMerge();
    }

    private List<List<String>> sorted(List<List<String>> accounts) {
        List<List<String>> result = new ArrayList<>();
        for (List<String> account : accounts) {
            result.add(new ArrayList<>(account));
        }
        result.sort((a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                int cmp = a.get(i).compareTo(b.get(i));
                if (cmp != 0) return cmp;
            }
            return Integer.compare(a.size(), b.size());
        });
        return result;
    }

    @Test
    @DisplayName("Example 1: Accounts with shared emails merge together")
    void example1() {
        List<List<String>> accounts = List.of(
                List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                List.of("John", "johnsmith@mail.com", "john00@mail.com"),
                List.of("Mary", "mary@mail.com"),
                List.of("John", "johnnybravo@mail.com")
        );
        List<List<String>> expected = List.of(
                List.of("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"),
                List.of("John", "johnnybravo@mail.com"),
                List.of("Mary", "mary@mail.com")
        );
        List<List<String>> result = solution.accountsMerge(accounts);
        assertEquals(sorted(expected), sorted(result));
    }

    @Test
    @DisplayName("Example 2: Duplicate accounts merge into one")
    void example2() {
        List<List<String>> accounts = List.of(
                List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"),
                List.of("Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin0@m.co"),
                List.of("Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co"),
                List.of("Hanzo", "Hanzo3@m.co", "Hanzo1@m.co", "Hanzo0@m.co"),
                List.of("Fern", "Fern5@m.co", "Fern1@m.co", "Fern0@m.co"),
                List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co")
        );
        List<List<String>> expected = List.of(
                List.of("Ethan", "Ethan0@m.co", "Ethan4@m.co", "Ethan5@m.co"),
                List.of("Fern", "Fern0@m.co", "Fern1@m.co", "Fern5@m.co"),
                List.of("Gabe", "Gabe0@m.co", "Gabe1@m.co", "Gabe3@m.co"),
                List.of("Hanzo", "Hanzo0@m.co", "Hanzo1@m.co", "Hanzo3@m.co"),
                List.of("Kevin", "Kevin0@m.co", "Kevin3@m.co", "Kevin5@m.co")
        );
        List<List<String>> result = solution.accountsMerge(accounts);
        assertEquals(sorted(expected), sorted(result));
    }

    @Test
    @DisplayName("Single account with one email")
    void singleAccount() {
        List<List<String>> accounts = List.of(
                List.of("Alice", "alice@mail.com")
        );
        List<List<String>> expected = List.of(
                List.of("Alice", "alice@mail.com")
        );
        List<List<String>> result = solution.accountsMerge(accounts);
        assertEquals(sorted(expected), sorted(result));
    }

    @Test
    @DisplayName("No accounts share emails — all stay separate")
    void noMerging() {
        List<List<String>> accounts = List.of(
                List.of("Alice", "a@mail.com"),
                List.of("Bob", "b@mail.com"),
                List.of("Carol", "c@mail.com")
        );
        List<List<String>> expected = List.of(
                List.of("Alice", "a@mail.com"),
                List.of("Bob", "b@mail.com"),
                List.of("Carol", "c@mail.com")
        );
        List<List<String>> result = solution.accountsMerge(accounts);
        assertEquals(sorted(expected), sorted(result));
    }

    @Test
    @DisplayName("Chain merge: three accounts linked through shared emails")
    void chainMerge() {
        List<List<String>> accounts = List.of(
                List.of("David", "d1@mail.com", "d2@mail.com"),
                List.of("David", "d2@mail.com", "d3@mail.com"),
                List.of("David", "d3@mail.com", "d4@mail.com")
        );
        List<List<String>> expected = List.of(
                List.of("David", "d1@mail.com", "d2@mail.com", "d3@mail.com", "d4@mail.com")
        );
        List<List<String>> result = solution.accountsMerge(accounts);
        assertEquals(sorted(expected), sorted(result));
    }

    @Test
    @DisplayName("Same name different people — no shared emails")
    void sameNameDifferentPeople() {
        List<List<String>> accounts = List.of(
                List.of("John", "john1@mail.com"),
                List.of("John", "john2@mail.com")
        );
        List<List<String>> expected = List.of(
                List.of("John", "john1@mail.com"),
                List.of("John", "john2@mail.com")
        );
        List<List<String>> result = solution.accountsMerge(accounts);
        assertEquals(sorted(expected), sorted(result));
    }
}
