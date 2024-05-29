package com.example.votify.config;
// Imports necessary classes from the Spring framework
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

import java.util.concurrent.Executor;

/**
 * Configuration class to enable and configure asynchronous processing in a Spring Boot application.
 */
@Configuration             // Marks this class as a configuration class (support for configuration and beans).
@EnableAsync               // Enables Spring's asynchronous method execution capability.
public class AsyncExecutionConfig implements AsyncConfigurer {

    @Value("${async.executor.corePoolSize:2}")  // Injects the core pool size from application properties or uses 2 as default.
    private int corePoolSize;

    @Value("${async.executor.maxPoolSize:10}")  // Injects the max pool size from application properties or uses 10 as default.
    private int maxPoolSize;

    @Value("${async.executor.queueCapacity:500}")  // Injects the queue capacity from application properties or uses 500 as default.
    private int queueCapacity;

    @Value("${async.executor.threadNamePrefix:AsyncExecutor-}")  // Injects the thread name prefix or uses 'AsyncExecutor-' as default.
    private String threadNamePrefix;

    /**
     * Defines the application's task executor for handling background tasks.
     *
     * @return Executor an instance of Executor specifically configured for handling asynchronous tasks.
     */
    @Override
    @Bean(name = "taskExecutor")  // Defines a bean named 'taskExecutor' to be managed by the Spring container.
    public Executor getAsyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(corePoolSize);             // Sets the number of threads to keep in the pool, even if they are idle.
        executor.setMaxPoolSize(maxPoolSize);               // Sets the maximum allowed number of threads in the pool.
        executor.setQueueCapacity(queueCapacity);           // Sets the capacity of the queue to hold tasks before they are executed.
        executor.setThreadNamePrefix(threadNamePrefix);     // Sets the prefix to use for naming worker threads in the thread pool.
        executor.setWaitForTasksToCompleteOnShutdown(true); // Ensures graceful shutdown by waiting for tasks to complete.
        executor.initialize();                              // Initializes the executor to make it ready for use.
        return executor;
    }
}