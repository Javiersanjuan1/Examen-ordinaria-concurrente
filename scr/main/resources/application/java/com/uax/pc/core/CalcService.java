package com.uax.pc.core;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class CalcService {

    private final Tarea tarea = new Tarea();
    private final DivisionByZeroHandler div0Handler;

    public CalcService(DivisionByZeroHandler div0Handler) {
        this.div0Handler = div0Handler;
    }

    @CircuitBreaker(name = "calc", fallbackMethod = "fallback")
    public double computeOneProtected() {
        try {
            return tarea.computeOne();
        } catch (ArithmeticException ex) {
            // “Tras capturar la excepción” llamamos al handler (aspect cuenta)
            div0Handler.onDivisionByZero(ex);
            // Re-lanzamos para que CircuitBreaker registre fallo y llame fallback
            throw ex;
        }
    }

    // Fallback: sustituye valores inválidos por aleatorios != 0
    public double fallback(Throwable t) {
        double masa = 1 + Math.random() * 9;
        int distancia = 1 + (int) (Math.random() * 9); // 1..9 nunca 0
        double G = 6.67430e-11;
        return (G * masa * masa) / distancia;
    }
}
