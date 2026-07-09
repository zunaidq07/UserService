package org.example.userservice.repositories;

import org.example.userservice.models.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
    public Token findByUserId(Long userId);

    Optional<Token> findByValue(String value);

    Optional<Token> findByValueAndDeletedEquals(String value, boolean deleted);
}
