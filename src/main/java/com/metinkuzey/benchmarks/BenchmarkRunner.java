package com.metinkuzey.benchmarks;

import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

public class BenchmarkRunner {

    public static void main(String[] args) throws RunnerException {
        Options options = new OptionsBuilder()
                .include("com.metinkuzey.benchmarks.benchmark.*")
                .forks(1)
                .warmupIterations(2)
                .measurementIterations(3)
                .build();

        new Runner(options).run();
    }
}
