package com.vit.shuttletracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // ✅ disables CSRF (fixes 403 for now)

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/login.html",
                                "/dashboard.html",
                                "/details.html",
                                "/admin.html",
                                "/add-shuttle.html",
                                "/edit-shuttle.html",
                                "/api/shuttles/**",
                                "/report.html",
                                "/api/reports/**")
                        .permitAll()

                        .anyRequest().authenticated() // ✅ ALWAYS LAST
                );

        return http.build();
    }
}