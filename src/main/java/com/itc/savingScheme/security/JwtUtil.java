package com.itc.savingScheme.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

/**
 * JwtUtil is a utility class that provides methods for generating and validating JWT tokens.
 * It uses the HS256 algorithm for signing the tokens.
 */
@Component
public class JwtUtil {
    // This class will handle JWT creation and validation
    public static String sessionToken = "";
    private String secret = "mySuperSecretKeyThatIsAtLeast32CharsLong"; // Ensure this key is at least 32 characters long for HS256
    private long expiration = 1000 * 60 * 60; // 1 hour
    private final Key key = Keys.hmacShaKeyFor(secret.getBytes());//Keys.secretKeyFor(SignatureAlgorithm.HS256);

    /**
     * Generates a JWT token for the given email.
     *
     * @param email The email to include in the token
     * @return The generated JWT token
     */
    public String generateToken(String email) {
        sessionToken = Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
        return sessionToken;
    }

    /**
     * Extracts the email from the given JWT token.
     *
     * @param token The JWT token
     * @return The email extracted from the token
     */
    public String extractEmail(String token) {
        return Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    /**
     * Validates the given JWT token against the provided email.
     *
     * @param token The JWT token to validate
     * @param email The email to check against the token
     * @return true if the token is valid and matches the email, false otherwise
     */
    public boolean validateToken(String token, String email) {
        try {
            String extractedEmail = extractEmail(token);
            return extractedEmail.equals(email) && !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if the given JWT token is expired.
     *
     * @param token The JWT token to check
     * @return true if the token is expired, false otherwise
     */
    private boolean isTokenExpired(String token) {
        Date expiration = Jwts.parser()
                .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new Date());
    }
}
