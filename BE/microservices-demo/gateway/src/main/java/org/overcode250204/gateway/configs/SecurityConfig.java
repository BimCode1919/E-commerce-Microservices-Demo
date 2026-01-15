package org.overcode250204.gateway.configs;

import lombok.RequiredArgsConstructor;
import org.overcode250204.gateway.exceptions.CustomAccessDeniedHandler;
import org.overcode250204.gateway.exceptions.CustomAuthenticationEntryPoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;


@EnableWebFluxSecurity
@Configuration
@RequiredArgsConstructor
public class SecurityConfig{
    private final CustomAccessDeniedHandler customAccessDeniedHandler;
    private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;

    @Bean
    public SecurityWebFilterChain securityFilterChain(ServerHttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .cors(cors ->{})
                .exceptionHandling(exception -> exception
                        .accessDeniedHandler(customAccessDeniedHandler)
                        .authenticationEntryPoint(customAuthenticationEntryPoint)
                )
                .authorizeExchange(exchange -> exchange
                        .pathMatchers("/identity-service/auth/**").permitAll()
                        .pathMatchers("/user-service/**").permitAll()
                        .pathMatchers("/product-service/**").permitAll()
                        .pathMatchers("/order-service/**").permitAll()
                        .pathMatchers("/payment-service/**").permitAll()
                        .pathMatchers("/stats-service/**").permitAll()
                        .pathMatchers("/paypal/**").permitAll()
                        .anyExchange().authenticated()
                )
                .build();
    }



}
