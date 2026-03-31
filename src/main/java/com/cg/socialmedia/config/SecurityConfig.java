package com.cg.socialmedia.config;

<<<<<<< HEAD
=======

>>>>>>> 2f5e880 (feat-added the service , dto, and mappeer implementation for feed api)
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
<<<<<<< HEAD
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/**").permitAll()
=======
                .csrf(csrf -> csrf.disable()) // Disable CSRF for testing
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/**").permitAll() // Permit all API requests for now
>>>>>>> 2f5e880 (feat-added the service , dto, and mappeer implementation for feed api)
                        .anyRequest().authenticated()
                );

        return http.build();
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> 2f5e880 (feat-added the service , dto, and mappeer implementation for feed api)
