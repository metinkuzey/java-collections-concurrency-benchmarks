package com.metinkuzey.benchmarks.benchmark;

import com.metinkuzey.benchmarks.infrastructure.CollectionFactory;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
public class MapReadWriteBenchmark {

    @State(Scope.Benchmark)
    public static class MapState {

        @Param({"CONCURRENT_HASH_MAP", "SYNCHRONIZED_HASH_MAP", "HASHTABLE"})
        public String mapType;

        @Param({"10000"})
        public int initialSize;

        public Map<Integer, Integer> map;

        @Setup(Level.Trial)
        public void setup() {
            map = switch (mapType) {
                case "CONCURRENT_HASH_MAP" -> CollectionFactory.concurrentHashMap(initialSize);
                case "SYNCHRONIZED_HASH_MAP" -> CollectionFactory.synchronizedHashMap(initialSize);
                case "HASHTABLE" -> CollectionFactory.hashtable(initialSize);
                default -> throw new IllegalArgumentException("Unsupported mapType: " + mapType);
            };
        }
    }

    @Benchmark
    @Threads(4)
    public int mixedReadWrite(MapState state) {
        int key = ThreadLocalRandom.current().nextInt(state.initialSize);
        int chance = ThreadLocalRandom.current().nextInt(100);

        if (chance < 80) {
            return state.map.getOrDefault(key, -1);
        }
        state.map.put(key, key + 1);
        return key;
    }
}
