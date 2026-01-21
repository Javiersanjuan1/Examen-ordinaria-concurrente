package com.uax.pc.core;

public record BenchmarkRequest(int particles, BenchmarkMode mode, double threadFactor) {}
