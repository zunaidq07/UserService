package org.example.userservice.services;

import org.example.userservice.dtos.LogoutRequestDto;
import org.example.userservice.dtos.SignUpRequestDto;
import org.example.userservice.exceptions.InvalidCredentialsException;
import org.example.userservice.exceptions.UserAlreadyExistsException;
import org.example.userservice.exceptions.UserNotFoundException;
import org.example.userservice.models.Token;
import org.example.userservice.models.User;
import org.example.userservice.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private UserRepository userRepository;
    private TokenService tokenService;

    public UserService(
        UserRepository userRepository,
        TokenService tokenService,
        BCryptPasswordEncoder bCryptPasswordEncoder
    ) {
        this.userRepository = userRepository;
        this.tokenService = tokenService;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public Token login(String email, String password) {
        System.out.println("inside service" + email + " " + password);
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if (optionalUser.isEmpty()) {
            throw new UserNotFoundException("User does not exist or wrong credentials");
        }
        User user = optionalUser.get();
        if(!bCryptPasswordEncoder.matches(password, user.getHashedPassword())){
            throw new InvalidCredentialsException("Invalid email or password");
        }
        System.out.println("email: " + optionalUser.get().getEmail() + " password: " + optionalUser.get().getHashedPassword());
        return tokenService.generateToken(user);
    }

    public User createUser(SignUpRequestDto signUpRequestDto) {
        Optional<User> optionalUser = userRepository.findByEmail(signUpRequestDto.getEmail());

        if (optionalUser.isPresent()) {
            throw new UserAlreadyExistsException("User already exists");
        }

        User user = new User();
        user.setEmail(signUpRequestDto.getEmail());
        user.setName(signUpRequestDto.getName());
        user.setHashedPassword(bCryptPasswordEncoder.encode(signUpRequestDto.getPassword()));
        return userRepository.save(user);
    }

    public void logout(LogoutRequestDto logoutRequestDto){
        Token token = tokenService.getToken(logoutRequestDto.getToken())
                .orElseThrow(() ->
                        new UserNotFoundException("Token not found"));

        tokenService.deleteToken(token);
    }
}
