package com.bank.authservice.service;

import com.bank.authservice.domain.User;
import com.bank.authservice.dto.RegisterRequest;
import com.bank.authservice.respository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public User register(RegisterRequest request) {
        System.out.println(request.getUsername());
        User user = User.builder().username(request.getUsername()).password(passwordEncoder.encode(request.getPassword()))
                .branchId(request.getBranchId()).employeeCode(request.getEmployeeCode()).enabled(true)
//                .accountNonLocked(true)
//                .failedAttempts(0)
//                .lockTime(null)
                .accountNonLocked(true)
                .email(request.getEmail()).phoneNumber(request.getPhoneNumber())
                .build();
        return userRepo.save(user);
    }
    public User findByUserName(String userName) {
        return userRepo.findByUsername(userName).orElseThrow(()-> new RuntimeException("User not fount: "+userName));
    }
}
