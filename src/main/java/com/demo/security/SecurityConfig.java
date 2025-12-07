package com.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@EnableMethodSecurity
@Configuration
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .userDetailsService(customUserDetailsService)

            .authorizeHttpRequests(auth -> auth
            	    .requestMatchers("/", "/home", "/register", "/login", "/css/**", "/js/**", "/images/**").permitAll()
            	    .requestMatchers("/admin/**").hasRole("ADMIN")
            	    .anyRequest().authenticated()
            	)


            .formLogin(login -> login
                    .loginPage("/login")
                    .successHandler((request, response, authentication) -> {
                        var roles = authentication.getAuthorities();
                        if (roles.stream().anyMatch(r -> r.getAuthority().equals("ROLE_ADMIN"))) {
                            response.sendRedirect("/admin");
                        } else {
                            response.sendRedirect("/medicines");
                        }
                    })
                    .permitAll()
            )

            // ✅ FIXED LOGOUT
            .logout(logout -> logout
                    .logoutUrl("/logout")
                    .logoutSuccessUrl("/")  // <-- Home page redirect
                    .permitAll()
            );

        return http.build();
    }
}
