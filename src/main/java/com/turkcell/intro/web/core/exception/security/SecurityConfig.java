package com.turkcell.intro.web.core.exception.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(authz -> authz
                // Swagger UI ve API dökümantasyonuna genel erişime izin ver
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                // Kitap API'sine genel erişime izin ver
                .requestMatchers("/api/books/**").permitAll()
                // Diğer yaygın uç noktalara genel erişime izin ver
                .requestMatchers("/api/v1/**").permitAll()
                // Diğer tüm istekler için kimlik doğrulama gerekli
                // .anyRequest().authenticated()
                .anyRequest().permitAll()
            );
        return http.build();
    }
}