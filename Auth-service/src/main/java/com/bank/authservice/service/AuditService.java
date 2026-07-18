package com.bank.authservice.service;

import com.bank.authservice.audit.LoginAuditEntity;
import com.bank.authservice.respository.LoginAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditService {
    private final LoginAuditRepository loginAuditRepository;

    public void logSuccess(String username,String ipAddress){
        loginAuditRepository.save(LoginAuditEntity.builder().username(username).success(true).ipAddress(ipAddress).loginTime(LocalDateTime.now()).build());
    }

    public void logFailure(String username,String ipAddress, String reason){
         loginAuditRepository.save(LoginAuditEntity.builder().username(username).success(false).reason(reason).loginTime(LocalDateTime.now()).build());
    }
}
