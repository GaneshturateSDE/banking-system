package com.bank.authservice.service;

import com.bank.authservice.domain.User;
import com.bank.authservice.respository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private  final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final OtpService otpService;
    private final SmsService smsService;
    private final EmailService emailService;


    public ResponseEntity<?> login( String username, String password, HttpServletRequest request) {
        User user = userService.findByUserName(username);

// 1. Check if account is locked
        if (!user.isAccountNonLocked()) {

            // Lock expired
            if (user.getLockTime() != null &&
                    user.getLockTime().plusMinutes(15).isBefore(LocalDateTime.now())) {

                user.setAccountNonLocked(true);
                user.setFailedAttempts(0);
                user.setLockTime(null);
                userRepository.save(user);

            } else {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Account locked. Try again after 15 minutes."));
            }
        }

// 2. Verify password
        if (!passwordEncoder.matches(password, user.getPassword())) {

            int attempts = user.getFailedAttempts() + 1;
            user.setFailedAttempts(attempts);

            if (attempts >= 5) {
                user.setAccountNonLocked(false);
                user.setLockTime(LocalDateTime.now());
            }

            userRepository.save(user);

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid credentials"));
        }

// 3. Reset failed attempts after successful login
        user.setFailedAttempts(0);
        user.setLockTime(null);
        userRepository.save(user);

// 4. Generate OTP
        String ip = request.getRemoteAddr();
        String deviceId = request.getHeader("X-Device-Id");

        String otp = otpService.generatorOtp(username, ip, deviceId);

        smsService.sendOtp(user.getPhoneNumber(), otp);
        emailService.sendOtp(user.getEmail(), otp);

        return ResponseEntity.ok(Map.of("message", "OTP sent successfully"));
    }
}

