package com.mnc.auth.config;

import com.mnc.auth.security.JwtAuthenticationFilter;
import com.mnc.auth.security.JwtUtils;
import com.mnc.auth.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // ✅ Constructor injection removed, since we now define it as a bean
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(JwtUtils jwtUtils, UserService userService) {
        return new JwtAuthenticationFilter(jwtUtils, userService);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/api/auth/**").permitAll()
                    .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
            .exceptionHandling(ex -> ex
                    .authenticationEntryPoint((request, response, authException) -> {
                        System.out.println("🔥 AUTH ENTRY POINT triggered — likely 401/403 for: " + request.getRequestURI());
                        authException.printStackTrace();
                        response.sendError(HttpServletResponse.SC_FORBIDDEN, "Forbidden");
                    })
            );

        // ✅ Debug request logging filter
        http.addFilterBefore((servletRequest, servletResponse, filterChain) -> {
            HttpServletRequest request = (HttpServletRequest) servletRequest;
            HttpServletResponse response = (HttpServletResponse) servletResponse;

            System.out.println("➡️  Incoming request: " + request.getMethod() + " " + request.getRequestURI());
            filterChain.doFilter(request, response);
            System.out.println("⬅️  Response status for " + request.getRequestURI() + ": " + response.getStatus());
        }, JwtAuthenticationFilter.class);

        return http.build();
    }
}
