package com.kira.developdatamodel.config;

import com.kira.developdatamodel.service.CustomUserDetailsService;
import com.kira.developdatamodel.util.JwtAuthenticationEntryPoint;
import com.kira.developdatamodel.util.JwtAuthenticationFilter;
import com.kira.developdatamodel.util.JwtUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final CustomUserDetailsService customUserDetailsService;
    private final JwtUtil jwtUtil;

    public SecurityConfig(JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint,
                          CustomUserDetailsService customUserDetailsService,
                          JwtUtil jwtUtil) {
        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
        this.customUserDetailsService = customUserDetailsService;
        this.jwtUtil = jwtUtil;
    }

    // 修改Bean方法名称，避免冲突
    @Bean
    public JwtAuthenticationFilter authenticationJwtTokenFilter() {
        return new JwtAuthenticationFilter(jwtUtil, customUserDetailsService);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 禁用CSRF
                .csrf(csrf -> csrf.disable())

                // 会话管理：无状态
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 异常处理
                .exceptionHandling(exception -> exception.authenticationEntryPoint(jwtAuthenticationEntryPoint))

                // 请求授权
                .authorizeHttpRequests(auth -> auth
                        // 允许公开访问的接口
                        .requestMatchers("/api/financial-advisors/register", "/api/financial-advisors/login").permitAll()
                        .requestMatchers("/api/clients/register", "/api/clients/login").permitAll()
                        .requestMatchers("/api/securities/**").permitAll() // 证券信息公开
                        .requestMatchers("/api/portfolios/**").permitAll()
                        .requestMatchers("/actuator/**").permitAll() // 监控接口
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll() // Swagger文档

                        // 财务顾问接口
                        .requestMatchers("/api/advisors/**").hasRole("ADVISOR")

                        // 客户接口
                        .requestMatchers("/api/clients/**").hasAnyRole("CLIENT", "ADVISOR")

                        // 投资组合接口
                        .requestMatchers("/api/portfolios/**").hasAnyRole("CLIENT", "ADVISOR")

                        // 投资组合证券接口
                        .requestMatchers("/api/portfolio-securities/**").hasAnyRole("CLIENT", "ADVISOR")

                        // 其他所有请求需要认证
                        .anyRequest().authenticated()
                );

        // 使用修改后的Bean名称
        http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}
