package com.example.NguyenHuynhThuHien_java.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.security.Key;

@Component
public class JwtTokenUtil {

    private final Key key = Keys.hmacShaKeyFor("MY_SUPER_SECRET_KEY_123456789012345678901234567890".getBytes());
    private final long EXPIRATION_TIME = 86400000; // 1 ngày

    // Tạo token
    public String generateToken(String username, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // Lấy username từ token
    public String getUsername(String token) {
        return parseClaims(token).getBody().getSubject();
    }

    // Lấy role từ token
    public String getRole(String token) {
        return (String) parseClaims(token).getBody().get("role");
    }

    // Kiểm tra token hết hạn chưa
    public boolean isTokenExpired(String token) {
        return parseClaims(token).getBody().getExpiration().before(new Date());
    }

    // Xác thực token hợp lệ
    public boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private Jws<Claims> parseClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
    }
}
