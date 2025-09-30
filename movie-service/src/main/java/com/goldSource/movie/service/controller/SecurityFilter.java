package com.goldSource.movie.service.controller;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityFilter {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // disable CSRF first
                .csrf(csrf -> csrf.disable())
                // allow frames (for H2)
                .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()))
                // then authorization rules
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/movies").permitAll()
                        .requestMatchers("/movies/**").permitAll()
                        .requestMatchers("/ratings").permitAll()
                        .requestMatchers("/ratings/**").permitAll()

                        .requestMatchers(
                                "/v3/api-docs",
                                "/v3/api-docs/**",
                                "/swagger-ui.html",
                                "/swagger-ui/**"
                        ).permitAll()
                        .anyRequest().authenticated()
                );


        return http.build();
    }
}
