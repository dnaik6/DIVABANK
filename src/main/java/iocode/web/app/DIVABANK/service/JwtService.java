package iocode.web.app.DIVABANK.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwtSecret}")
    private String jwtSecret;

    private static final long EXPIRATION_TIME = 86400000; // 24h

    // Create the secret signing key
    private SecretKey generateKey() {
        byte[] keyBytes = jwtSecret.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Create a JWT
    public String generateToken(String username) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + EXPIRATION_TIME);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiration)
                .signWith(generateKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // Parse and extract all claims
    public Claims extractClaims(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(generateKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (JwtException e) {
            throw new RuntimeException("Invalid token", e);
        }
    }

    // Extract username
    public String extractSubject(String token) {
        return extractClaims(token).getSubject();
    }

    // Validate JWT
    public boolean isTokenValid(String token) {
        return new Date().before(extractExpiration(token));
    }

    // Extract expiration time
    public Date extractExpiration(String token) {
        return extractClaims(token).getExpiration();
    }
}
