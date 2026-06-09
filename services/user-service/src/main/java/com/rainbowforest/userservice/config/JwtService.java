// package com.rainbowforest.userservice.config;

// import io.jsonwebtoken.Jwts;
// import io.jsonwebtoken.SignatureAlgorithm;
// import io.jsonwebtoken.security.Keys;
// import org.springframework.stereotype.Service;

// import java.security.Key;
// import java.util.Date;
// import java.util.HashMap;
// import java.util.Map;

// @Service
// public class JwtService {

//     // Chuỗi bí mật tối thiểu 32 ký tự để ký mã hóa
//     private static final String SECRET = "9a4f2c8d3b7a1e5f8g2h6i0j4k3l1m2n3o4p5q6r7s8t9u0v1w2x3y4z5a6b7c8d";
    
//     // Thời gian sống của Token: 24 giờ
//     private static final long EXPIRATION_TIME = 86400000; 

//     private Key getSigningKey() {
//         return Keys.hmacShaKeyFor(SECRET.getBytes());
//     }

//     public String generateToken(String username, String role) {
//         Map<String, Object> claims = new HashMap<>();
//         claims.put("role", role); // Lưu quyền hạn (ROLE_USER/ADMIN) vào Payload

//         // CÚ PHÁP CHUẨN ĐÃ FIX LỖI CHO JJWT 0.11.5
//         return Jwts.builder()
//                 .setClaims(claims) // Thiết lập claims trước
//                 .setSubject(username) // Sau đó mới set Subject
//                 .setIssuedAt(new Date(System.currentTimeMillis()))
//                 .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
//                 .signWith(getSigningKey(), SignatureAlgorithm.HS256) // Ký mã hóa bằng khóa bí mật
//                 .compact();
//     }
// }