package com.rainbowforest.userservice.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    // Chuỗi bí mật tối thiểu 32 ký tự để ký mã hóa (Bạn có thể đổi tùy ý)
    private static final String SECRET = "9a4f2c8d3b7a1e5f8g2h6i0j4k3l1m2n3o4p5q6r7s8t9u0v1w2x3y4z5a6b7c8d";
    
    // Thời gian sống của Token: 24 giờ
    private static final long EXPIRATION_TIME = 86400000; 

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public String generateToken(String username, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role); // Đút quyền hạn (ROLE_USER/ADMIN) vào trong payload của Token

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
}