package grind75.problems.medium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("HashTable")
@Tag("LinkedList")
@Tag("Design")
@DisplayName("LeetCode #146 - LRU Cache")
class LRUCacheTest {

    @Test
    @DisplayName("Example 1: put/get sequence with capacity 2")
    void example1() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        assertEquals(1, cache.get(1));
        cache.put(3, 3);    // evicts key 2
        assertEquals(-1, cache.get(2));
        cache.put(4, 4);    // evicts key 1
        assertEquals(-1, cache.get(1));
        assertEquals(3, cache.get(3));
        assertEquals(4, cache.get(4));
    }

    @Test
    @DisplayName("Get non-existent key returns -1")
    void getNonExistent() {
        LRUCache cache = new LRUCache(2);
        assertEquals(-1, cache.get(1));
    }

    @Test
    @DisplayName("Capacity 1: each put evicts previous")
    void capacityOne() {
        LRUCache cache = new LRUCache(1);
        cache.put(1, 10);
        assertEquals(10, cache.get(1));
        cache.put(2, 20);
        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
    }

    @Test
    @DisplayName("Update existing key does not change capacity")
    void updateExistingKey() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        cache.put(1, 10);  // update, not insert
        assertEquals(10, cache.get(1));
        assertEquals(2, cache.get(2));
    }

    @Test
    @DisplayName("Get refreshes key as recently used")
    void getRefreshesKey() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        cache.get(1);       // refresh key 1
        cache.put(3, 3);    // should evict key 2 (least recently used)
        assertEquals(-1, cache.get(2));
        assertEquals(1, cache.get(1));
        assertEquals(3, cache.get(3));
    }

    @Test
    @DisplayName("Put refreshes key as recently used")
    void putRefreshesKey() {
        LRUCache cache = new LRUCache(2);
        cache.put(2, 1);
        cache.put(1, 1);
        cache.put(2, 3);    // refresh key 2
        cache.put(4, 1);    // should evict key 1 (least recently used)
        assertEquals(-1, cache.get(1));
        assertEquals(3, cache.get(2));
        assertEquals(1, cache.get(4));
    }
}
