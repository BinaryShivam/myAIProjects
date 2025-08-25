package com.itc.savingScheme.security;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * SecurityConfig is a configuration class that sets up security for the application.
 * It defines the password encoder and the security filter chain.
 * The security filter chain specifies which endpoints are secured and which are publicly accessible.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   JwtAuthenticationFilter jwtAuthFilter) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",               // root
                                "/index.html",     // main static page
                                "/css/**",         // if you add styles later
                                "/js/**",          // if you split scripts
                                "/images/**",       // if you use images
                                "/auth/register",   //User registration
                                "/auth/login",       // User login
                                "/swagger-ui.html", // Swagger UI main page
                                "/swagger-ui/**",  // Swagger UI resources
                                "/v3/api-docs/**", // OpenAPI documentation
                                "/swagger-resources/**", // Swagger resources
                                "/webjars/**" // WebJars resources
                        ).permitAll()
                        .anyRequest().authenticated()
                ).exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.setContentType("application/json");
                            response.getWriter().write("{\"error\": \"You are not logged in\"}");
                        })
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
