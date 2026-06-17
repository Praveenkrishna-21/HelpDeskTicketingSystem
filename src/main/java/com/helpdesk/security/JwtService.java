package com.helpdesk.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * Simple JWT service using Auth0 java-jwt library.
 * Responsibilities:
 * - Generate JWT tokens
 * - Validate tokens
 * - Extract email (subject) from token
 */
@Service
public class JwtService {

    private final Algorithm algorithm;
    private final JWTVerifier verifier;
    private final long expirationMs;

    public JwtService(@Value("${jwt.secret:default_jwt_secret}") String secret,
                      @Value("${jwt.expiration-ms:3600000}") long expirationMs) {
        // Use HMAC256 algorithm with a secret from application.properties
        this.algorithm = Algorithm.HMAC256(secret);
        this.verifier = JWT.require(algorithm).build();
        this.expirationMs = expirationMs;
    }

    /**
     * Generates a JWT token with the provided email as subject.
     */
    public String generateToken(String email) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expirationMs);
        return JWT.create()
                .withSubject(email)
                .withIssuedAt(now)
                .withExpiresAt(expiry)
                .sign(algorithm);
    }

    /**
     * Validates token and returns true if valid.
     */
    public boolean validateToken(String token) {
        try {
            verifier.verify(token);
            return true;
        } catch (JWTVerificationException ex) {
            return false;
        }
    }

    /**
     * Extracts email (subject) from the token.
     */
    public String extractEmail(String token) {
        DecodedJWT decoded = verifier.verify(token);
        return decoded.getSubject();
    }
}

