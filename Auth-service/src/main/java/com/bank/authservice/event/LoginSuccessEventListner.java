package com.bank.authservice.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LoginSuccessEventListner {

    @EventListener
    public void onSuccess(AuthenticationSuccessEvent authenticationSuccessEvent){
              log.info("login Success user {}",authenticationSuccessEvent.getAuthentication().getName());
    }
}
