package com.example.companymanagement.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> {})
                .authorizeHttpRequests(auth -> auth

                        // ================= PUBLIC =================
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        .requestMatchers("/api/v1/client/email/**").permitAll()
                        .requestMatchers("/internal/**").permitAll()
                        .requestMatchers("/uploads/**").permitAll()

                        // ================= PUBLIC MASTER =================
                        .requestMatchers("/api/v1/permissions/**").permitAll()

                        // ================= ADMIN ONLY =================
                        .requestMatchers("/api/v1/companies/**").hasAuthority("ADMIN")
                        .requestMatchers("/api/v1/modules/**").hasAuthority("ADMIN")
                        .requestMatchers("/api/v1/user-mappers/**").hasAuthority("ADMIN")

                        // ================= CLIENT LIST ACCESS =================
                        // THIS IS CHANGE
                        .requestMatchers(HttpMethod.GET, "/api/v1/client/**")
                        .hasAnyAuthority("ADMIN", "CLIENT", "EMPLOYEE")

                        .requestMatchers("/api/v1/client/**")
                        .hasAuthority("ADMIN")

                        // ================= FILE =================
                        .requestMatchers("/api/v1/file/**")
                        .hasAnyAuthority("ADMIN","CLIENT","EMPLOYEE")

                        .requestMatchers("/api/v1/file-mapping/**")
                        .hasAnyAuthority("ADMIN","CLIENT","EMPLOYEE")

                        // ================= EMPLOYEE =================
                        .requestMatchers("/api/v1/employee/**")
                        .hasAnyAuthority("ADMIN","EMPLOYEE")

                        // ================= CHATBOT =================
                        // THIS IS CHANGE
                        .requestMatchers(HttpMethod.GET, "/api/v1/chatbot/**")
                        .hasAnyAuthority("ADMIN", "CLIENT")

                        .requestMatchers("/api/v1/chatbot/**")
                        .hasAuthority("ADMIN")

                        // ================= ALL LOGGED USERS =================
                        .requestMatchers("/api/v1/**").authenticated()
                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtFilter , UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
