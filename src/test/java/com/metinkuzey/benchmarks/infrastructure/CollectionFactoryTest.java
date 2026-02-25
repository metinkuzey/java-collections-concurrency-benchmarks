package com.metinkuzey.benchmarks.infrastructure;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import org.junit.jupiter.api.Test;

class CollectionFactoryTest {

    @Test
    void shouldSeedConcurrentHashMap() {
        Map<Integer, Integer> map = CollectionFactory.concurrentHashMap(100);
        assertEquals(100, map.size());
    }

    @Test
    void shouldSeedSynchronizedMap() {
        Map<Integer, Integer> map = CollectionFactory.synchronizedHashMap(50);
        assertEquals(50, map.size());
    }

    @Test
    void shouldSeedHashtable() {
        Map<Integer, Integer> map = CollectionFactory.hashtable(25);
        assertEquals(25, map.size());
    }
}
