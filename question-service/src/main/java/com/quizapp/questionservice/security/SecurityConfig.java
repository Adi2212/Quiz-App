package com.quizapp.questionservice.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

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

                        // ✅ Teacher Only (Add Question)
                        .requestMatchers(HttpMethod.POST, "/question/add")
                        .hasRole("TEACHER")

                        // ✅ Teacher Only (View All Questions)
                        .requestMatchers(HttpMethod.GET, "/question/allQuestions")
                        .hasRole("TEACHER")

                        // ✅ Student + Teacher Both Allowed
                        .requestMatchers(
                                "/question/generate",
                                "/question/getQuestions",
                                "/question/getScore",
                                "/question/category/**"
                        ).hasAnyRole("TEACHER", "STUDENT")

                        // Everything Else Protected
                        .anyRequest().authenticated()
                )

                // Add JWT Filter
                .addFilterBefore(jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
