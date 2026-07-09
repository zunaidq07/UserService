package org.example.userservice.controllers;

import jakarta.validation.constraints.NotNull;
import lombok.NonNull;
import org.example.userservice.dtos.*;
import org.example.userservice.models.Token;
import org.example.userservice.models.User;
import org.example.userservice.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
        @RequestBody LoginRequestDto loginRequestDto
    ) {
        String token = userService.login(
            loginRequestDto.getEmail(),
            loginRequestDto.getPassword()
        );
        System.out.println("inside controller" + token);

        LoginResponseDto responseDto = new LoginResponseDto();
        responseDto.setToken(token);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/signup")
    public ResponseEntity<SignUpResponseDto> signUp(
        @RequestBody SignUpRequestDto signUpRequestDto
    ) {
        System.out.println(signUpRequestDto);
        User user = userService.createUser(signUpRequestDto);
        SignUpResponseDto responseDto = toSignUpResponseDto(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
        @RequestBody LogoutRequestDto logoutRequestDto
    ){
        userService.logout(logoutRequestDto.getToken());
        return ResponseEntity.noContent().build();

//        return ResponseEntity.ok().build();
    }

    @PostMapping("/validate/{token}")
    public User validateToken(@PathVariable("token") @NonNull String token){
        return userService.validateToken(token);
    }

    public SignUpResponseDto toSignUpResponseDto(User user) {
        if (user == null) {
            return null;
        }
        SignUpResponseDto dto = new SignUpResponseDto();
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setEmailVerified(Boolean.TRUE.equals(user.getIsEmailVerified()));
        return dto;
    }




}
