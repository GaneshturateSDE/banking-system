package com.bank.authservice.event;

import com.bank.authservice.domain.User;
import com.bank.authservice.respository.UserRepository;
import com.bank.authservice.service.EmailService;
import com.bank.authservice.service.OtpService;
import com.bank.authservice.service.SmsService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OtpLoginSuccessHandler implements AuthenticationSuccessHandler {
    private final OtpService otpService;
    private final EmailService emailService;
    private final SmsService smsService;
    private final UserRepository userRepository;


    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
       String username=authentication.getName();
        User user=userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("user not found"));
        String otp=otpService.generatorOtp(username,request.getRemoteAddr(),request.getHeader("X-Device-Id"));

        if (!user.getEmail().isBlank()) {
           emailService.sendOtp(user.getEmail(),otp);
        }

        if(!user.getPhoneNumber().isBlank()){
            smsService.sendOtp(user.getPhoneNumber(),otp);
        }
    }
}
