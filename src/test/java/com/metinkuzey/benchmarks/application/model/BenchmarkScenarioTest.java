package com.metinkuzey.benchmarks.application.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BenchmarkScenarioTest {

    @Test
    void shouldCreateValidScenario() {
        BenchmarkScenario scenario = new BenchmarkScenario(10_000, 8);
        assertEquals(10_000, scenario.initialSize());
        assertEquals(8, scenario.threadCount());
    }

    @Test
    void shouldRejectNegativeInitialSize() {
        assertThrows(IllegalArgumentException.class, () -> new BenchmarkScenario(-1, 4));
    }

    @Test
    void shouldRejectNonPositiveThreadCount() {
        assertThrows(IllegalArgumentException.class, () -> new BenchmarkScenario(10, 0));
    }
}
