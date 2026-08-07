package com.example.demo.rest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
public class SecurityConfiguration {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http.authorizeHttpRequests(authorize  -> authorize .
                // "auth.anyRequest()" --> Creates an authorization rule that applies to any HTTP request that hasn't already matched an earlier rule.
                        anyRequest().
                // ".authenticated()" --> For the requests we just selected, require an authenticated user. anyRequest().authenticated(): require auth. user for ant request.
                        authenticated())
                .formLogin(withDefaults());
        return http.build();

        /*

        ---> The endpoint "/users" does not require login, the rest does.

           http.authorizeHttpRequests(auth -> auth
                    .requestMatchers(HttpMethod.POST, "/users").permitAll()
                    .anyRequest().authenticated())
            .formLogin(withDefaults());
        return http.build();

        ---> Permitting other endpoints:
                    .requestMatchers(
                    "/login",
                    "/css/**",
                    "/js/**"
            ).permitAll()

        ---> Customization:
                    auth
                .requestMatchers("/register").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated();
                AKA: If request is /register:    allow everybody
                    else if request starts with /admin:    require ADMIN role
                    else:    require login

        >->->->>> Rules are evaluated in order, and Spring Security applies the first matching rule.


        Customizing login:
            .formLogin(form -> form
                .loginPage("/my-login")
                .defaultSuccessUrl("/library")
)
        */
    }
}
