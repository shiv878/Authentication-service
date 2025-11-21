package com.authservice.service;

import com.authservice.dto.AuthRequest;
import com.authservice.entity.User;
import org.springframework.http.ResponseEntity;

public interface UserService {
    void saveUser(User user);

   String generateToken(AuthRequest authRequest);

    void validateToken(String token);
}
