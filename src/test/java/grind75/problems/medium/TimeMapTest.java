package grind75.problems.medium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("BinarySearch")
@Tag("HashTable")
@Tag("Design")
@DisplayName("LeetCode #981 - Time Based Key-Value Store")
class TimeMapTest {

    @Test
    @DisplayName("Example 1: set/get sequence with foo/bar")
    void example1() {
        TimeMap timeMap = new TimeMap();
        timeMap.set("foo", "bar", 1);
        assertEquals("bar", timeMap.get("foo", 1));
        assertEquals("bar", timeMap.get("foo", 3));
        timeMap.set("foo", "bar2", 4);
        assertEquals("bar2", timeMap.get("foo", 4));
        assertEquals("bar2", timeMap.get("foo", 5));
    }

    @Test
    @DisplayName("Get with timestamp before any set returns empty string")
    void getBeforeAnySet() {
        TimeMap timeMap = new TimeMap();
        timeMap.set("foo", "bar", 2);
        assertEquals("", timeMap.get("foo", 1));
    }

    @Test
    @DisplayName("Get non-existent key returns empty string")
    void getNonExistentKey() {
        TimeMap timeMap = new TimeMap();
        assertEquals("", timeMap.get("foo", 1));
    }

    @Test
    @DisplayName("Multiple keys stored independently")
    void multipleKeys() {
        TimeMap timeMap = new TimeMap();
        timeMap.set("foo", "bar", 1);
        timeMap.set("baz", "qux", 2);
        assertEquals("bar", timeMap.get("foo", 2));
        assertEquals("qux", timeMap.get("baz", 2));
        assertEquals("", timeMap.get("baz", 1));
    }

    @Test
    @DisplayName("Multiple values for same key at different timestamps")
    void multipleValuesForSameKey() {
        TimeMap timeMap = new TimeMap();
        timeMap.set("love", "high", 10);
        timeMap.set("love", "low", 20);
        assertEquals("high", timeMap.get("love", 10));
        assertEquals("high", timeMap.get("love", 15));
        assertEquals("low", timeMap.get("love", 20));
        assertEquals("low", timeMap.get("love", 25));
    }

    @Test
    @DisplayName("Exact timestamp match returns that value")
    void exactTimestampMatch() {
        TimeMap timeMap = new TimeMap();
        timeMap.set("key", "a", 1);
        timeMap.set("key", "b", 5);
        timeMap.set("key", "c", 10);
        assertEquals("a", timeMap.get("key", 1));
        assertEquals("b", timeMap.get("key", 5));
        assertEquals("c", timeMap.get("key", 10));
    }
}
