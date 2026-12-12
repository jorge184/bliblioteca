package com.integradora.principal.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    PasswordEncoder encoder() { return PasswordEncoderFactories.createDelegatingPasswordEncoder(); }

    @Bean
    UserDetailsService account(@Value("${API_USER:}") String user, @Value("${API_PASS:}") String pass, PasswordEncoder encoder) {
        if (user.isBlank() || pass.isBlank()) throw new IllegalStateException("API_USER y API_PASS son obligatorios");
        return new InMemoryUserDetailsManager(User.withUsername(user).password(encoder.encode(pass)).roles("EDITOR").build());
    }

    @Bean
    SecurityFilterChain reglas(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());
        http.authorizeHttpRequests(reglas -> reglas
                .requestMatchers(HttpMethod.GET, "/**").permitAll()
                .requestMatchers("/**").authenticated());
        http.httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
