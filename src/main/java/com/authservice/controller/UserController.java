package com.authservice.controller;

import com.authservice.dto.AuthRequest;
import com.authservice.entity.User;
import com.authservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@Component
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/registerUser")
    public ResponseEntity<String> registerUser(@RequestBody User user){
        try {
            userService.saveUser(user);
            return new ResponseEntity<>("user is created", HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("exception occured while registering user", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getToken")
    public ResponseEntity<String> generateToken(@RequestBody AuthRequest authRequest){
        try {
       String token=  userService.generateToken(authRequest);
       return new ResponseEntity<>(token, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("exception occured while generating token", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/validateToken/{token}")
    public ResponseEntity<String> validateToken(@PathVariable String token){
        try {
            userService.validateToken(token);
            return new ResponseEntity<>("token is valid", HttpStatus.OK);
        }catch (Exception e){
            throw new RuntimeException("token is invalid");
        }
    }
}
