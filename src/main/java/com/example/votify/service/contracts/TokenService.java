package com.example.votify.service.contracts;

import com.example.votify.domain.user.Token;

public interface TokenService {

    String generateToken();

    boolean isTokenValid(String token, Long facilitatorId);

    Token saveToken(Long facilitatorId);
}

