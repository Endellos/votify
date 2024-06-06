package com.example.votify.config;

import net.datafaker.Faker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * Configuration class for setting up the Faker library.
 *
 * This class provides a Faker bean for generating fake data.
 */
@Configuration
public class FakerConfig {

    @Bean
    public Faker dataFaker() {
        return new Faker();
    }
}

