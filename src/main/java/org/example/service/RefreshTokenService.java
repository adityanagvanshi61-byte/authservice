package org.example.service;

import org.example.entitiies.RefreshToken;
import org.example.entitiies.UserInfo;
import org.example.repository.RefreshTokenRepo;
import org.example.repository.UserRepo;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {
    private final RefreshTokenRepo refreshTokenRepo;
    private final UserRepo userRepo;

    public RefreshTokenService(RefreshTokenRepo refreshTokenRepo, UserRepo userRepo) {
        this.refreshTokenRepo = refreshTokenRepo;
        this.userRepo = userRepo;
    }

    public RefreshToken createRefreshToken(String username) {
        UserInfo u = userRepo.findByUsername(username);
        if (u == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        RefreshToken refreshToken = RefreshToken.builder()
                .userInfo(u)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusSeconds(600000))
                .build();
        return refreshTokenRepo.save(refreshToken);
    }

    public RefreshToken verifyRefreshToken(RefreshToken token) {
        if (token.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepo.delete(token);
            throw new RuntimeException("Refresh token expired");
        }
        return token;
    }
    public RefreshToken verifyExpiration(RefreshToken token) {
        return verifyRefreshToken(token);
    }
    public Optional<RefreshToken> findByToken(String token) {
        return  refreshTokenRepo.findByToken(token);
    }
}
