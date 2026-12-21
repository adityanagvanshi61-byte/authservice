package org.example.controller;

import org.example.request.AuthRequestDto;
import org.example.service.JwtService;
import org.example.service.RefreshTokenService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TokenControllerTest {
    @Test
    void invalidCredentialsReturnUnauthorized() {
        AuthenticationManager authenticationManager = mock(AuthenticationManager.class);
        when(authenticationManager.authenticate(any(Authentication.class)))
                .thenThrow(new BadCredentialsException("invalid credentials"));
        TokenController controller = new TokenController(
                authenticationManager, mock(RefreshTokenService.class), mock(JwtService.class));

        var response = controller.AuthenticateAndGetToken(new AuthRequestDto("alice", "wrong"));

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }
}
