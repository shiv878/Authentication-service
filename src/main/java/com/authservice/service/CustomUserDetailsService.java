package com.authservice.service;

import com.authservice.dto.CustomeUserDetails;
import com.authservice.entity.User;
import com.authservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private  UserRepository userRepository;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User userbyname = userRepository.findByUsername(username);
        if(userbyname==null){
            throw new UsernameNotFoundException("username not found for name =="+username);
        }
return new CustomeUserDetails(userbyname.getUsername(),userbyname.getPassword());
    }
}
