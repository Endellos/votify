package be.kdg.votify.service.contracts;

import be.kdg.votify.domain.user.Token;

public interface TokenService {

    String generateToken();

    boolean isTokenValid(String token, Long facilitatorId);

    Token saveToken(Long facilitatorId);
}

