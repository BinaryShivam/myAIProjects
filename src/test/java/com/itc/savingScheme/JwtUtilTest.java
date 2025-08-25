package com.itc.savingScheme;

import com.itc.savingScheme.security.JwtUtil;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class JwtUtilTest {
    private final String secret = "mySuperSecretKeyThatIsAtLeast32CharsLong"; // must match yours
    private final JwtUtil jwtUtil = new JwtUtil();

    @Test
    void testGenerateAndValidateToken() {
        String username = "shivam@example.com";
        String token = jwtUtil.generateToken(username);

        assertNotNull(token);
        assertEquals(username, jwtUtil.extractEmail(token));
        assertTrue(jwtUtil.validateToken(token, username));
    }

    @Test
    void testInvalidToken() {
        String fakeToken = "abcd.efgh.ijkl";
        assertThrows(Exception.class, () -> jwtUtil.extractEmail(fakeToken));
    }
    //write test method to test isTokenExpired method
    @Test
    void testIsTokenExpired(){
        String expiredToken = Jwts.builder()
                .setSubject("expired@example.com")
                .setIssuedAt(new Date(System.currentTimeMillis() - 1000 * 60 * 60)) // 1 hour in the past
                .setExpiration(new Date(System.currentTimeMillis() - 1000 * 60)) // Expired 1 minute ago
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }
}
