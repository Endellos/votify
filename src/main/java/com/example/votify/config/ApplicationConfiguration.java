package com.example.votify.config;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Configuration class for the Votify application.
 *
 * This class enables asynchronous processing and
 * provides a ModelMapper bean for object mapping.
 */
@Configuration
@EnableAsync
public class ApplicationConfiguration {
        @Bean
        ModelMapper modelMapper() {
            return new ModelMapper();
        }
    }