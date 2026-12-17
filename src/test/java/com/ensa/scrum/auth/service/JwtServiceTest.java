package com.ensa.scrum.auth.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtServiceTest {
    private static final String SIGNING_SECRET = "MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=";
    private static final String OTHER_SECRET = "YWJjZGVmMDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODk=";
    private static final long EXPIRATION_MS = 3600000;

    @Test
    void generatedTokenCanBeParsed() {
        JwtService jwtService = new JwtService(SIGNING_SECRET, EXPIRATION_MS);
        UserDetails user = User.withUsername("user@example.com")
                .password("password")
                .authorities("USER")
                .build();

        String token = jwtService.generateToken(user);
        Claims claims = Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(SIGNING_SECRET)))
                .build()
                .parseSignedClaims(token)
                .getPayload();

        assertEquals(user.getUsername(), jwtService.extractUsername(token));
        assertEquals(EXPIRATION_MS, claims.getExpiration().getTime() - claims.getIssuedAt().getTime());
        assertTrue(jwtService.isTokenValid(token, user));
        assertThrows(JwtException.class, () -> new JwtService(OTHER_SECRET, EXPIRATION_MS).extractUsername(token));
    }
}