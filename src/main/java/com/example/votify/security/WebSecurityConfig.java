package com.example.votify.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.IOException;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

//    TODO: fix the security configuration urls
    @Bean
    SecurityFilterChain filterChain(final HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> {
            auth.requestMatchers("/").permitAll()
                    .requestMatchers("/issues").permitAll()
                    .requestMatchers(
                            antMatcher("/css/**"),
                            antMatcher("/js/**"),
                            antMatcher("/webjars/**")
                    ).permitAll()
                    .anyRequest().authenticated();
        });
        http.formLogin(formLogin -> formLogin.loginPage("/login").permitAll());
        http.csrf(csrf -> csrf.disable());
        http.exceptionHandling(handling -> {
            handling.authenticationEntryPoint(new AuthenticationEntryPoint(){

                @Override
                public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws  IOException {
                    if (request.getRequestURI().startsWith("/api")){
                        response.setStatus(HttpStatus.FORBIDDEN.value());
                    }else {
                        response.sendRedirect("/login");
                    }
                }
            });
        });
        return http.build();
    }



    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public WebMvcConfigurer corsConfigurer() {

        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:9000");
            }
        };
    }




}
