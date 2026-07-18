package com.bank.authservice.controller;

import com.bank.authservice.domain.User;
import com.bank.authservice.respository.UserRepository;
import com.bank.authservice.service.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class LoginController {
    private  final AuditService auditService;
    private final AuthService authService;

    @PostMapping("/login-success")
    public  void  loginSuccess(@RequestParam  String username, HttpServletRequest request){
              auditService.logSuccess(username,request.getRemoteAddr());
    }

    @PostMapping("/login-failure")
    public  void loginFailure(@RequestParam String username,@RequestParam String reason,HttpServletRequest request){
        auditService.logFailure(username,request.getRemoteAddr(),reason);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam("username") String username,@RequestParam("password") String password,HttpServletRequest request){
       return authService.login(username,password,request);
    }
}
