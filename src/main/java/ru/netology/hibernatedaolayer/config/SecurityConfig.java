package ru.netology.hibernatedaolayer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Настраиваем правила доступа к endpoint'ам.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Отключаем CSRF для удобства тестирования через curl/Postman
                .csrf(csrf -> csrf.disable())
                // Настраиваем правила авторизации
                .authorizeHttpRequests(auth -> auth
                        // Endpoint /persons/by-full-name доступен всем (без авторизации)
                        .requestMatchers("/persons/by-full-name").permitAll()
                        // Все остальные endpoint'ы требуют авторизации
                        .anyRequest().authenticated()
                )
                // Включаем стандартную форму логина Spring Security
                .formLogin(form -> form.permitAll());

        return http.build();
    }

    /**
     * Регистрируем пользователей в памяти приложения.
     * В реальном проекте данные брались бы из БД через UserDetailsService.
     */
    @Bean
    public InMemoryUserDetailsManager userDetailsService(
            PasswordEncoder passwordEncoder) {

        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("password"))
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin"))
                .roles("USER", "ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    /**
     * Кодировщик паролей
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}