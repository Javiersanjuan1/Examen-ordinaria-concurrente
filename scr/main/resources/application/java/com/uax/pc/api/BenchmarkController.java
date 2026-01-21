package com.uax.pc.api;

import com.uax.pc.core.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/benchmark")
public class BenchmarkController {

    private final BenchmarkRunner runner;

    public BenchmarkController(BenchmarkRunner runner) {
        this.runner = runner;
    }

    @GetMapping
    public BenchmarkResult run(
            @RequestParam(defaultValue = "1000") int particles,
            @RequestParam(defaultValue = "SEQUENTIAL") BenchmarkMode mode,
            @RequestParam(defaultValue = "1.0") double threadFactor
    ) {
        return runner.run(new BenchmarkRequest(particles, mode, threadFactor));
    }
}
