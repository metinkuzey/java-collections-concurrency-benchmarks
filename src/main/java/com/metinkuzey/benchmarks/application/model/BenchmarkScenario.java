package com.metinkuzey.benchmarks.application.model;

public record BenchmarkScenario(int initialSize, int threadCount) {

    public BenchmarkScenario {
        if (initialSize < 0) {
            throw new IllegalArgumentException("initialSize must be >= 0");
        }
        if (threadCount <= 0) {
            throw new IllegalArgumentException("threadCount must be > 0");
        }
    }
}
