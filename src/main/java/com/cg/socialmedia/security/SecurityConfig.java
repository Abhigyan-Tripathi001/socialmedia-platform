package com.cg.socialmedia.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            //  disable csrf (for APIs)
            .csrf(csrf -> csrf.disable())

            //  no session (JWT stateless)
            .sessionManagement(session ->
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            //  API authorization rules
//            .authorizeHttpRequests(auth -> auth
//
//                //  allow login API
//                .requestMatchers("/api/auth/**").permitAll()
//
//                //  allow Thymeleaf pages
////                .requestMatchers("/", "/login", "/css/**", "/js/**").permitAll()
//                .requestMatchers("/","/feed", "/login", "/home","/profile", "/friends", "/messages", "/notifications", "/css/**", "/js/**").permitAll()
//
//                //  everything else needs token
//                .anyRequest().authenticated()
//            )
                .authorizeHttpRequests(auth -> auth

                        // ✅ allow login API
                        .requestMatchers("/api/auth/**").permitAll()

                        // ✅ allow frontend pages + static files
                        .requestMatchers("/", "/login", "/css/**", "/js/**").permitAll()

                        // 🔒 EVERYTHING ELSE needs JWT
                        .anyRequest().authenticated()
                )

            //  add JWT filter
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    //  Required for authentication (future use)
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}