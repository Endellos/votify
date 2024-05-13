package com.example.votify.service.impl;

import com.example.votify.domain.user.Token;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.persistance.TokenRepository;
import com.example.votify.service.contracts.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.UUID;
import java.time.LocalDateTime;

@Service
public class TokenServiceImp implements TokenService {

    private static final long TOKEN_EXPIRATION_DURATION_MINUTES = 60; // Token expiration duration in minutes

    @Autowired
    private TokenRepository tokenRepository;

    public String generateToken() {
        return UUID.randomUUID().toString();
    }

    public boolean isTokenValid(String token, Long facilitatorId) {
        Token tokenEntity = tokenRepository.findByToken(token).orElse(null);
        if (tokenEntity ==null || tokenEntity.getExpirationTimestamp().isBefore(LocalDateTime.now()) || tokenEntity.getFacilitatorId() != facilitatorId) {
            return false; // Token not found or expired
        }
        return true;
    }

    public Token saveToken( Long facilitatorId) {
        Token tokenEntity = new Token();
        tokenEntity.setToken(generateToken());
        tokenEntity.setFacilitatorId(facilitatorId);
        tokenEntity.setExpirationTimestamp(LocalDateTime.now().plusMinutes(TOKEN_EXPIRATION_DURATION_MINUTES));
        return tokenRepository.save(tokenEntity);
    }
}
