package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("Trie")
@Tag("Design")
@DisplayName("LeetCode #208 - Implement Trie (Prefix Tree)")
class TrieTest {

    private Trie trie;

    @BeforeEach
    void setUp() {
        trie = new Trie();
    }

    @Test
    @DisplayName("Example: insert 'apple', search 'apple'→true, search 'app'→false, startsWith 'app'→true, insert 'app', search 'app'→true")
    void example1() {
        trie.insert("apple");
        assertTrue(trie.search("apple"));
        assertFalse(trie.search("app"));
        assertTrue(trie.startsWith("app"));
        trie.insert("app");
        assertTrue(trie.search("app"));
    }

    @Test
    @DisplayName("Search non-existent word: search 'hello' → false")
    void searchNonExistent() {
        assertFalse(trie.search("hello"));
    }

    @Test
    @DisplayName("StartsWith non-existent prefix: startsWith 'xyz' → false")
    void startsWithNonExistent() {
        assertFalse(trie.startsWith("xyz"));
    }

    @Test
    @DisplayName("Insert and search single character: insert 'a', search 'a'→true")
    void singleCharacter() {
        trie.insert("a");
        assertTrue(trie.search("a"));
        assertTrue(trie.startsWith("a"));
    }

    @Test
    @DisplayName("Multiple words with shared prefix: insert 'car','card','care'")
    void sharedPrefix() {
        trie.insert("car");
        trie.insert("card");
        trie.insert("care");
        assertTrue(trie.search("car"));
        assertTrue(trie.search("card"));
        assertTrue(trie.search("care"));
        assertFalse(trie.search("ca"));
        assertTrue(trie.startsWith("car"));
        assertTrue(trie.startsWith("ca"));
    }

    @Test
    @DisplayName("StartsWith full word: insert 'hello', startsWith 'hello'→true")
    void startsWithFullWord() {
        trie.insert("hello");
        assertTrue(trie.startsWith("hello"));
    }

    @Test
    @DisplayName("Insert duplicate word: insert 'test' twice, search 'test'→true")
    void insertDuplicate() {
        trie.insert("test");
        trie.insert("test");
        assertTrue(trie.search("test"));
    }
}
