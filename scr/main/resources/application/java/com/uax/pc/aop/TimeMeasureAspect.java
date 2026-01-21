package com.uax.pc.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

@Aspect
@Component
public class TimeMeasureAspect {
    private final AtomicLong lastSequentialMs = new AtomicLong(-1);

    @Around("execution(public double com.uax.pc.core.BenchmarkRunner.runSequential(..))")
    public Object timeSequential(ProceedingJoinPoint pjp) throws Throwable {
        long t0 = System.nanoTime();
        Object out = pjp.proceed();
        long ms = (System.nanoTime() - t0) / 1_000_000;

        lastSequentialMs.set(ms);
        System.out.println("[Aspecto: Medición de tiempo]");
        System.out.println("Tiempo de ejecución secuencial: " + ms + " ms");
        System.out.println("Speedup: 1.0");
        System.out.println("Eficiencia: 1.0");
        return out;
    }

    @Around("execution(public double com.uax.pc.core.BenchmarkRunner.runConcurrent(..)) && args(particles,poolSize)")
    public Object timeConcurrent(ProceedingJoinPoint pjp, int particles, int poolSize) throws Throwable {
        long t0 = System.nanoTime();
        Object out = pjp.proceed();
        long ms = (System.nanoTime() - t0) / 1_000_000;

        long seq = lastSequentialMs.get();
        if (seq > 0) {
            double speedup = (seq * 1.0 / ms);
            double efficiency = speedup / poolSize;

            System.out.println("[Aspecto: Medición de tiempo]");
            System.out.println("Inicio de ejecución concurrente...");
            System.out.println("Tiempo total de ejecución concurrente: " + ms + " ms");
            System.out.printf("Speedup: %.2f%n", speedup);
            System.out.printf("Eficiencia: %.2f%n", efficiency);
        }
        return out;
    }
}
