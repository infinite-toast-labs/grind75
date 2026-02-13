package grind75.problems.hard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("BFS")
@Tag("HashTable")
@DisplayName("LeetCode #127 - Word Ladder")
class WordLadderTest {

    private WordLadder solution;

    @BeforeEach
    void setUp() {
        solution = new WordLadder();
    }

    @Test
    @DisplayName("Example 1: hit -> cog with full word list -> 5")
    void example1() {
        List<String> wordList = Arrays.asList("hot", "dot", "dog", "lot", "log", "cog");
        assertEquals(5, solution.ladderLength("hit", "cog", wordList));
    }

    @Test
    @DisplayName("Example 2: hit -> cog without cog in list -> 0")
    void example2() {
        List<String> wordList = Arrays.asList("hot", "dot", "dog", "lot", "log");
        assertEquals(0, solution.ladderLength("hit", "cog", wordList));
    }

    @Test
    @DisplayName("Single transformation: a -> c with [c] -> 2")
    void singleTransformation() {
        List<String> wordList = Arrays.asList("a", "b", "c");
        assertEquals(2, solution.ladderLength("a", "c", wordList));
    }

    @Test
    @DisplayName("No path exists: beginWord=\"hot\", endWord=\"dog\", wordList=[\"dog\"] -> 0")
    void noPathExists() {
        List<String> wordList = Arrays.asList("dog");
        assertEquals(0, solution.ladderLength("hot", "dog", wordList));
    }

    @Test
    @DisplayName("Direct neighbor: hot -> dot with [dot] -> 2")
    void directNeighbor() {
        List<String> wordList = Arrays.asList("dot");
        assertEquals(2, solution.ladderLength("hot", "dot", wordList));
    }

    @Test
    @DisplayName("Longer path: beginWord=\"hit\", endWord=\"cog\" -> 5")
    void longerPath() {
        List<String> wordList = Arrays.asList("hot", "dot", "dog", "lot", "log", "cog");
        assertEquals(5, solution.ladderLength("hit", "cog", wordList));
    }

    @Test
    @DisplayName("Empty word list -> 0")
    void emptyWordList() {
        List<String> wordList = List.of();
        assertEquals(0, solution.ladderLength("hit", "cog", wordList));
    }
}
