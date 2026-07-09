package org.example.userservice.services;

import org.example.userservice.models.Token;
import org.example.userservice.models.User;
import org.example.userservice.repositories.TokenRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
public class TokenService {
    private TokenRepository tokenRepository;
    public TokenService(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }
    public Token generateToken(User user) {
        System.out.println("inside generate token");
        Token token = new Token();
        token.setUser(user);
        token.setValue(
                user.getEmail() + "_" +
                        UUID.randomUUID().toString().substring(0, 8)
        );
        Date expiryDate = Date.from(Instant.now().plusSeconds(3600));
        token.setExpiryAt(expiryDate);
        return tokenRepository.save(token);
    }

    public Optional<Token> getToken(String tokenValue) {
        return tokenRepository.findByValue(tokenValue);
    }

    public void deleteToken(Token token){
        tokenRepository.delete(token);
    }
}
