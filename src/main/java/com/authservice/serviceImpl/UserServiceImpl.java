package com.authservice.serviceImpl;

import com.authservice.dto.AuthRequest;
import com.authservice.entity.User;
import com.authservice.repository.UserRepository;
import com.authservice.service.UserService;
import com.authservice.utility.JWTUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    private final JWTUtil jwtUtil;


    private  final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    public UserServiceImpl(UserRepository userRepository, JWTUtil jwtUtil) {
        this.userRepository = userRepository;

        this.jwtUtil = jwtUtil;
    }

    @Override
    public void saveUser(User user) {

        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userRepository.save(user);
        }catch (Exception e){
         log.error(e.getMessage());
            throw new RuntimeException("Exception occured while saving user");
        }

    }

    @Override
    public String generateToken(AuthRequest authRequest) {
        return jwtUtil.generateToken(authRequest);
    }

    @Override
    public void validateToken(String token) {
        jwtUtil.validateToken(token);
    }
}
