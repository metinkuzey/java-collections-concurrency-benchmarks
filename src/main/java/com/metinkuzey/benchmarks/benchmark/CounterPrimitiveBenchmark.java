package com.metinkuzey.benchmarks.benchmark;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;

@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
public class CounterPrimitiveBenchmark {

    @State(Scope.Benchmark)
    public static class AtomicLongState {
        private final AtomicLong counter = new AtomicLong();
    }

    @State(Scope.Benchmark)
    public static class LongAdderState {
        private final LongAdder counter = new LongAdder();
    }

    @State(Scope.Benchmark)
    public static class SynchronizedCounterState {
        private long counter;

        public synchronized long incrementAndGet() {
            counter++;
            return counter;
        }
    }

    @Benchmark
    @Threads(8)
    public long atomicLongIncrement(AtomicLongState state) {
        return state.counter.incrementAndGet();
    }

    @Benchmark
    @Threads(8)
    public long longAdderIncrement(LongAdderState state) {
        state.counter.increment();
        return state.counter.sum();
    }

    @Benchmark
    @Threads(8)
    public long synchronizedIncrement(SynchronizedCounterState state) {
        return state.incrementAndGet();
    }
}
