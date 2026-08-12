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
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize  -> authorize
                        .requestMatchers("/books").hasRole("ADMIN")
                .anyRequest().authenticated())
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
