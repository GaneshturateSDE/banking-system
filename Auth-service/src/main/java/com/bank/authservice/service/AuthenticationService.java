package com.bank.authservice.service;

import com.bank.authservice.domain.User;
import com.bank.authservice.respository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private  final UserRepository userRepository;

    public User authenticate(String username){
        return userRepository.findByUsername(username).filter(User::isEnabled).orElseThrow(()->new BadCredentialsException("invalid user or disabled user"));
    }
}
