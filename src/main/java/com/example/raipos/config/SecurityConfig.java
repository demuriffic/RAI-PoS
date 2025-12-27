package com.example.raipos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Disable CSRF (Common for REST APIs, crucial for Postman/Testing)
                .csrf(AbstractHttpConfigurer::disable)

                // 2. Define the Access Rules (The "Firewall")
                .authorizeHttpRequests(auth -> auth
                        // SWAGGER: Allow everyone to see the documentation
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()

                        // PUBLIC/STAFF: Can only LOOK at products (GET)
                        .requestMatchers(HttpMethod.GET, "/api/products/**").hasAnyRole("STAFF", "ADMIN")

                        // ADMIN: Can change inventory (POST, PUT, DELETE)
                        .requestMatchers(HttpMethod.POST, "/api/products/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/products/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/products/**").hasRole("ADMIN")

                        // SALES: Anyone with a login can make a sale
                        .requestMatchers("/api/sales/**").authenticated()

                        // Default: If I forgot a rule, block it.
                        .anyRequest().authenticated()
                )

                // 3. Enable Basic Authentication (Simple popup login)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // Create two hardcoded users for testing (In production, these come from DB)
        UserDetails admin = User.builder()
                .username("admin")
                .password("{noop}admin123") // {noop} means "no encryption" (demo only)
                .roles("ADMIN")
                .build();

        UserDetails staff = User.builder()
                .username("staff")
                .password("{noop}staff123")
                .roles("STAFF")
                .build();

        return new InMemoryUserDetailsManager(admin, staff);
    }
}