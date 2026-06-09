package com.rainbowforest.apigateway.filter; // Nhớ sửa đúng package của Gateway bạn đang chạy nhé

import java.security.Key;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter extends AbstractGatewayFilterFactory<JwtAuthenticationFilter.Config> {

    private static final String SECRET = "9a4f2c8d3b7a1e5f8g2h6i0j4k3l1m2n3o4p5q6r7s8t9u0v1w2x3y4z5a6b7c8d";

    public JwtAuthenticationFilter() {
        super(Config.class);
    }

    public static class Config {
        // Lớp chứa cấu hình nếu cần mở rộng
    }

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();

            // 1. Cho phép các API Đăng ký / Đăng nhập đi qua tự do không cần Token
            String path = request.getURI().getPath();
            if (path.contains("/users/login") || path.contains("/users/register")) {
                return chain.filter(exchange);
            }

            // 2. Kiểm tra xem request có gửi kèm Header Authorization không
            if (!request.getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
                return onError(exchange, "Thieu chuoi Header Authorization!", HttpStatus.UNAUTHORIZED);
            }

            String authHeader = request.getHeaders().getOrEmpty(HttpHeaders.AUTHORIZATION).get(0);
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return onError(exchange, "Dinh dang Token khong hop le!", HttpStatus.UNAUTHORIZED);
            }

            // Cắt chuỗi lấy Token nguyên bản
            String token = authHeader.substring(7);

            try {
                // 3. Tiến hành giải mã Token xem có hợp lệ hoặc hết hạn không
                Jwts.parserBuilder()
                        .setSigningKey(getSigningKey())
                        .build()
                        .parseClaimsJws(token);
                        
            } catch (Exception e) {
                return onError(exchange, "Token da het han hoac khong hop le!", HttpStatus.UNAUTHORIZED);
            }

            // Nếu mọi thứ hợp lệ, cho phép request đi tiếp vào các service con (Product, Order...)
            return chain.filter(exchange);
        };
    }

    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus status) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        return response.setComplete();
    }
}