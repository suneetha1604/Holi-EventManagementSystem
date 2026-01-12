package com.tcs.users.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.tcs.users.entities.UserEntity;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	private final String secret = "MySuperSecureJwtSecretKeyForHS256Algorithm12345";
    private final long expiry = 86400000; // 1 day

    public String generateToken(UserEntity user) {

        return Jwts.builder()
                .subject(user.getEmail())
                .claim("userId", user.getId())
                .claim("role", user.getRole().name())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiry))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();
    }
}
