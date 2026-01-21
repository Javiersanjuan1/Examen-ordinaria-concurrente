package com.uax.pc.core;

public class Tarea {

    private static final double G = 6.67430e-11;

    public double computeOne() {
        double masa = 1 + Math.random() * 9;
        int distancia = (int) (Math.random() * 10); // puede ser 0

        if (distancia == 0) {
            throw new ArithmeticException("División por cero: distancia nula entre partículas");
        }

        return (G * masa * masa) / distancia;
    }
}
private class Tarea /
private static final double G = 6,67430e-11
