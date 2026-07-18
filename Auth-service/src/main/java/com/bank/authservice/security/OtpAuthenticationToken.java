package com.bank.authservice.security;

import lombok.Getter;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.server.authorization.authentication.OAuth2AuthorizationGrantAuthenticationToken;

import java.util.Map;
import java.util.Set;

@Getter
public class OtpAuthenticationToken extends OAuth2AuthorizationGrantAuthenticationToken {

    private final String otp;
   private final String username;
   private final String ip;
   private  final  String deviceId;

    public OtpAuthenticationToken(Authentication principal, Set<String> scopes, Map<String, Object> additionalParameters){
               super(new AuthorizationGrantType("otp"),principal,additionalParameters);
               this.otp=(String) additionalParameters.get("otp");
               this.username=(String) additionalParameters.get("username");
               this.ip=(String) additionalParameters.get("ip");
               this.deviceId=(String) additionalParameters.get("deviceId");
    }


}
