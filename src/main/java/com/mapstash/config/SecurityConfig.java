package com.mapstash.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
@ConditionalOnProperty(name = "mapstash.auth.enabled", havingValue = "true")
public class SecurityConfig {

    // comma-separated patterns to permit without auth, e.g. /health,/css/**,/js/**,/api/public/**
    @Value("${mapstash.auth.permit-urls:}")
    private String permitUrls;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        List<String> permits = parsePermitUrls(permitUrls);

        http
            // enable OAuth2 login (OIDC)
            .oauth2Login(Customizer.withDefaults())
            // logout: redirect to root on logout
            .logout(logout -> logout.logoutSuccessUrl("/").invalidateHttpSession(true).deleteCookies("JSESSIONID"))
            .csrf(csrf -> csrf.disable()) // disable CSRF to simplify API calls; change if needed
            .authorizeHttpRequests(auth -> {
                // static and public endpoints - always permit
                auth.requestMatchers(
                        "/", "/index", "/css/**", "/js/**", "/images/**", "/webjars/**", "/error").permitAll();

                // permit any additional patterns specified via property
                permits.forEach(pattern -> auth.requestMatchers(pattern).permitAll());

                // everything else requires authentication
                auth.anyRequest().authenticated();
            });

        return http.build();
    }

    private List<String> parsePermitUrls(String csv) {
        if (csv == null || csv.trim().isEmpty()) {
            return List.of();
        }
        return Arrays.stream(csv.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }
}
