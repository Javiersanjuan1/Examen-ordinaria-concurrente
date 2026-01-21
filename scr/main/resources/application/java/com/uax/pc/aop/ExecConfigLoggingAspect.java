package com.uax.pc.aop;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicBoolean;

@Aspect
@Component
public class ExecConfigLoggingAspect {
    private final AtomicBoolean loggedThisExecution = new AtomicBoolean(false);

    @Before("execution(public com.uax.pc.core.BenchmarkResult com.uax.pc.core.BenchmarkRunner.run(..))")
    public void resetPerExecution() {
        loggedThisExecution.set(false);
    }

    @Before("execution(public double com.uax.pc.core.BenchmarkRunner.runSequential(..)) && args(particles)")
    public void logSeqOnce(int particles) {
        if (loggedThisExecution.compareAndSet(false, true)) {
            System.out.println("[Aspecto: Registro automático de configuración de ejecución]");
            System.out.println("Modo de ejecución: SECUENCIAL");
            System.out.println("Número de partículas: " + particles);
            System.out.println("Pool de hilos: N/A");
        }
    }

    @Before("execution(public double com.uax.pc.core.BenchmarkRunner.runConcurrent(..)) && args(particles,poolSize)")
    public void logConcOnce(int particles, int poolSize) {
        if (loggedThisExecution.compareAndSet(false, true)) {
            System.out.println("[Aspecto: Registro automático de configuración de ejecución]");
            System.out.println("Modo de ejecución: CONCURRENTE");
            System.out.println("Número de partículas: " + particles);
            System.out.println("Pool de hilos: " + poolSize);
        }
    }
}
