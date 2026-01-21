package com.uax.pc.core;

import org.springframework.stereotype.Component;

@Component
public class DivisionByZeroHandler {
    public void onDivisionByZero(ArithmeticException ex) {
    }
}
