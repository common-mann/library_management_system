package com.rogue.library_management_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/h2-console/**").permitAll()   // allow H2 console
                .requestMatchers("/login", "/error").permitAll() // allow login & error pages
                .anyRequest().authenticated()                   // everything else requires auth
            )
            // .formLogin(form -> form
            //     .loginPage("/login")        // your custom login page
            //     .permitAll()                // allow everyone to see it
            // )
            // .formLogin(withDefaults()) // use default login page

            .logout(logout -> logout.permitAll()) // allow logout
            .csrf(csrf -> csrf.disable())         // disable CSRF for simplicity (esp. H2 console)
            // .csrf((csrf) -> csrf
            //     .ignoringRequestMatchers("/h2-console/**"))  // Disable CSRF for H2 (it uses POST)
    
            // .headers(headers -> headers.frameOptions(null).disable()); // allow frames for H2 console


            .headers((headers) -> headers
                .frameOptions((frameOptions) -> frameOptions.disable()));  // Allow frames for H2 UI
            
            
        return http.build();
    }
}
    