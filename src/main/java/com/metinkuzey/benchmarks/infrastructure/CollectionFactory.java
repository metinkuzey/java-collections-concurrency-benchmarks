package com.metinkuzey.benchmarks.infrastructure;

import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class CollectionFactory {

    private CollectionFactory() {
    }

    public static Map<Integer, Integer> concurrentHashMap(int initialSize) {
        Map<Integer, Integer> map = new ConcurrentHashMap<>();
        seed(map, initialSize);
        return map;
    }

    public static Map<Integer, Integer> synchronizedHashMap(int initialSize) {
        Map<Integer, Integer> map = Collections.synchronizedMap(new HashMap<>());
        seed(map, initialSize);
        return map;
    }

    public static Map<Integer, Integer> hashtable(int initialSize) {
        Map<Integer, Integer> map = new Hashtable<>();
        seed(map, initialSize);
        return map;
    }

    private static void seed(Map<Integer, Integer> map, int initialSize) {
        for (int i = 0; i < initialSize; i++) {
            map.put(i, i);
        }
    }
}
