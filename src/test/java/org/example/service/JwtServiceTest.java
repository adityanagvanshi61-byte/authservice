package org.example.service;

import io.jsonwebtoken.security.WeakKeyException;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtServiceTest {
    private static final String SECRET = Base64.getEncoder().encodeToString(
            "0123456789abcdef0123456789abcdef".getBytes(StandardCharsets.UTF_8));

    @Test
    void generatedTokenIsSignedForTheExpectedUser() {
        JwtService jwtService = new JwtService(SECRET);
        var user = User.withUsername("alice").password("unused").authorities("ROLE_USER").build();
        String token = jwtService.GenerateToken("alice");

        assertEquals("alice", jwtService.extractUsername(token));
        assertTrue(jwtService.validateToken(token, user));
        assertFalse(jwtService.validateToken(token,
                User.withUsername("bob").password("unused").authorities("ROLE_USER").build()));
    }

    @Test
    void rejectsSigningKeysShorterThan256Bits() {
        String weakSecret = Base64.getEncoder().encodeToString("too-short".getBytes(StandardCharsets.UTF_8));

        assertThrows(WeakKeyException.class, () -> new JwtService(weakSecret));
    }
}
