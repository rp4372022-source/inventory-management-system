package com.rutik.inventory_management.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value(("${jwt.expiration-ms}"))
    private Long jwtExpiration;

    private final CustomUserDetailsService customUserDetailsService;

    public String generateToken(String email){
        long currentTime = System.currentTimeMillis();
        return Jwts.builder()
                .subject(email)
//                .claims()
                .signWith(getSecretKey())
                .issuedAt(new Date(currentTime))
                .expiration(new Date(currentTime+jwtExpiration))
                .compact();
    }

    public boolean isTokenValid(String token, UserDetails userDetails){
        Claims claims = extractClaims(token);

        String tokenExtractedEmail = claims.getSubject();
        String email = userDetails.getUsername();

        return tokenExtractedEmail.equals(email);
    }

    private Claims extractClaims(String token){
        return Jwts.parser()
                .verifyWith(getSecretKey()).build()
                .parseSignedClaims(token)
                .getPayload();
    }
    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    public String extractEmail(String token) {
        return extractClaims(token).getSubject();
    }
}
