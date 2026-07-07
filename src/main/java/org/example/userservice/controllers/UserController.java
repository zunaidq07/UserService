package org.example.userservice.controllers;

import org.example.userservice.models.Token;
import org.example.userservice.models.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {


    public Token login() {
        return null;
    }

    public User signUp() {
        return null;
    }

    public ResponseEntity<Void> logout(){
        return null;
    }




}
