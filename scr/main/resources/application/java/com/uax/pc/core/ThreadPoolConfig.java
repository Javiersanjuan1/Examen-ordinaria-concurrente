package com.uax.pc.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
public class ThreadPoolConfig {

    @Bean(name = "benchmarkExecutor")
    public ThreadPoolTaskExecutor benchmarkExecutor() {
        ThreadPoolTaskExecutor ex = new ThreadPoolTaskExecutor();
        ex.setCorePoolSize(4);
        ex.setMaxPoolSize(4);
        ex.setQueueCapacity(100_000);
        ex.setThreadNamePrefix("bench-");
        ex.initialize();
        return ex;
    }
}
