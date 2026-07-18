package com.bank.authservice.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LoginFailuerEventListner {


    @EventListener
    public void onFailure(AuthenticationFailureBadCredentialsEvent failureBadCredentialsEvent){
        log.info("Login failed user {}",failureBadCredentialsEvent.getAuthentication().getName());
    }
}
