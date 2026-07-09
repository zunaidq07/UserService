package org.example.userservice.services;

import org.example.userservice.exceptions.UserNotFoundException;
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
    private JwtService jwtService;
    public TokenService(TokenRepository tokenRepository, JwtService jwtService) {
        this.tokenRepository = tokenRepository;
        this.jwtService = jwtService;
    }

    public String generateToken(User user) {
        System.out.println("inside generate token");
        Token token = new Token();
        token.setUser(user);
//        token.setValue(
//                user.getEmail() + "_" +
//                        UUID.randomUUID().toString().substring(0, 8)
//        );

        token.setValue(jwtService.generateToken(user));
        token.setDeleted(false);
        Date expiryDate = Date.from(Instant.now().plusSeconds(3600));
        token.setExpiryAt(expiryDate);
        return tokenRepository.save(token).getValue();
    }

    public Optional<Token> getToken(String tokenValue) {
        Optional<Token> optionalToken = tokenRepository.findByValueAndDeletedEquals(tokenValue, false);
        return optionalToken;
    }

    public void deleteToken(String token){
        Optional<Token> optionalToken = tokenRepository.findByValueAndDeletedEquals(token, false);

        if(optionalToken.isEmpty()){
            throw new UserNotFoundException("Token not found");
        }

        Token token1 = optionalToken.get();
        token1.setDeleted(true);
        tokenRepository.save(token1);
    }
}
