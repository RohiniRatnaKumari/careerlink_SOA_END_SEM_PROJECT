
package com.example.demo;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final SecretKey key = Keys.hmacShaKeyFor(
        "CareerLinkSecretKeyForJWTAuthentication2026".getBytes()
    );

    public String generateToken(String username, String role) {

        return Jwts.builder()
                .subject(username)
                .claim("role", role)
                .issuedAt(java.util.Date.from(Instant.now()))
                .expiration(java.util.Date.from(
                    Instant.now().plus(24, ChronoUnit.HOURS)))
                .signWith(key)
                .compact();
    }

    public SecretKey getKey() {
        return key;
    }
}
