package com.rainbowforest.userservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Mã hóa một chiều chuẩn BCrypt
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Tắt CSRF vì chúng ta dùng Stateless JWT
            .authorizeHttpRequests(auth -> auth
                // 🔥 SỬA TẠI ĐÂY: Bỏ chữ /api vì Gateway đã StripPrefix mất chữ này rồi!
                .requestMatchers("/users/**").permitAll() 
                // Cho phép thêm cả endpoint gốc nếu cần thiết
                .requestMatchers("/users/register", "/users/registration", "/users/login").permitAll()
                .requestMatchers("/catalog/**", "/products/**").permitAll()
                
                .anyRequest().authenticated() // Các API khác bắt buộc phải đăng nhập
            );
        return http.build();
    }
}