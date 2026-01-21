package com.uax.pc.core;

public record BenchmarkResult(
        BenchmarkMode mode,
        int particles,
        int poolSize,
        double result
) {}
