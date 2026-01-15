package org.overcode250204.gateway.filters;

import lombok.RequiredArgsConstructor;
import org.overcode250204.gateway.services.JwtService;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {
    private final JwtService jwtService;

    @Override
    public int getOrder() {
        return -1;
    }


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        if (path.startsWith("/identity-service/auth") || path.startsWith("/product-service/products") || path.startsWith("/payment-service/paypal") || path.startsWith("/paypal")) {
            return chain.filter(exchange);
        }

        String authorizationHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            return Mono.error(new BadCredentialsException("Missing or invalid Authorization header"));
        }

        String token = authorizationHeader.substring(7);

        final String username;

        try {
            username = jwtService.getUsernameFromToken(token);
            if (username == null || !jwtService.validateToken(token)) {
                return Mono.error(new BadCredentialsException("Invalid or expired JWT token"));
            }
        } catch (Exception e) {
            return Mono.error(new BadCredentialsException("Invalid JWT token format"));
        }

        List<String> addHeader = new ArrayList<>();
        List<String> roles = jwtService.getRolesFromToken(token);
        List<String> permissions = jwtService.getPermissionsFromToken(token);
        addHeader.addAll(roles);
        addHeader.addAll(permissions);

        ServerHttpRequest modifiedRequest = request.mutate()
                .header("X-User-Name", username)
                .headers(headers ->  headers.addAll("X-Roles", addHeader))
                .build();

        return chain.filter(exchange.mutate().request(modifiedRequest).build());
    }
}
