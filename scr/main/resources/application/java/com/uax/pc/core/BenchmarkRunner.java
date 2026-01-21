package com.uax.pc.core;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

@Service
public class BenchmarkRunner {

    private final ThreadPoolTaskExecutor executor;
    private final CalcService calcService;

    public BenchmarkRunner(ThreadPoolTaskExecutor benchmarkExecutor, CalcService calcService) {
        this.executor = benchmarkExecutor;
        this.calcService = calcService;
    }

    @Bulkhead(name = "benchmarkBulkhead", type = Bulkhead.Type.SEMAPHORE)
    public BenchmarkResult run(BenchmarkRequest req) {
        int poolSize = resolvePoolSize(req.threadFactor());

        if (req.mode() == BenchmarkMode.SEQUENTIAL) {
            double r = runSequential(req.particles());
            return new BenchmarkResult(req.mode(), req.particles(), 1, r);
        } else {
            double r = runConcurrent(req.particles(), poolSize);
            return new BenchmarkResult(req.mode(), req.particles(), poolSize, r);
        }
    }

    // Join point para AOP (tiempo/config)
    public double runSequential(int particles) {
        double acc = 0.0;
        for (int i = 0; i < particles; i++) {
            acc += calcService.computeOneProtected();
        }
        return acc;
    }

    // Join point para AOP (tiempo/config)
    public double runConcurrent(int particles, int poolSize) {
        executor.setCorePoolSize(poolSize);
        executor.setMaxPoolSize(poolSize);

        List<Future<Double>> futures = new ArrayList<>(particles);
        for (int i = 0; i < particles; i++) {
            // 1 iteración = 1 tarea
            futures.add(executor.submit(() -> calcService.computeOneProtected()));
        }

        double acc = 0.0;
        for (Future<Double> f : futures) {
            try {
                acc += f.get();
            } catch (Exception ignored) {
                // si Bulkhead/CircuitBreaker lanza otra excepción, puedes decidir valor neutro
            }
        }
        return acc;
    }

    private int resolvePoolSize(double factor) {
        int cores = Runtime.getRuntime().availableProcessors();
        int size = (int) Math.round(cores * factor);
        return Math.max(1, size);
    }
}
