package com.quizapp.quizservice.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final JwtAuthEntryPoint jwtAuthEntryPoint;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                // Disable CSRF
                .csrf(csrf -> csrf.disable())

                // Stateless Session
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Unauthorized Handler
                .exceptionHandling(ex ->
                        ex.authenticationEntryPoint(jwtAuthEntryPoint)
                )

                // Authorization Rules
                .authorizeHttpRequests(auth -> auth

                		.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // ✅ Teacher Only
                        .requestMatchers(HttpMethod.POST, "/quiz/create")
                        .hasRole("TEACHER")

                        // ✅ Student Only
                        .requestMatchers(HttpMethod.POST, "/quiz/submit/**")
                        .hasRole("STUDENT")

                        // ✅ Both Teacher + Student Can View Quiz
                        .requestMatchers(HttpMethod.GET, "/quiz/get/**")
                        .hasAnyRole("TEACHER", "STUDENT")

                        // Everything Else Protected
                        .anyRequest().authenticated()
                )

                // Add JWT Filter
                .addFilterBefore(jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
