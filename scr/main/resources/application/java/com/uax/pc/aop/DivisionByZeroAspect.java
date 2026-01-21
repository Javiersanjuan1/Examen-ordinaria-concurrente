package com.uax.pc.aop;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Aspect
@Component
public class DivisionByZeroAspect {
    private final AtomicInteger counter = new AtomicInteger(0);

    @After("execution(* com.uax.pc.core.DivisionByZeroHandler.onDivisionByZero(..))")
    public void incCounter() {
        counter.incrementAndGet();
    }

    public int getCount() {
        return counter.get();
    }
}
