package com.bank.authservice.security;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
public class OtpAuthenticationConverter implements AuthenticationConverter {


    @Override
    public @Nullable Authentication convert(HttpServletRequest request) {
        String grantType=request.getParameter("grant_type");
        String ip=request.getRemoteAddr();
        String deviceId=request.getHeader("X-Device-Id");
        if(!"otp".equals(grantType))
            return null;

        String username=request.getParameter("username");
        String otp=request.getParameter("otp");

        log.info("Grant: {}->IpAddres: {}->deviceId: {}->OTP: {}",grantType,ip,deviceId,otp);
        Authentication clientPrincipal= SecurityContextHolder.getContext().getAuthentication();


        return new OtpAuthenticationToken(clientPrincipal,null, Map.of("otp",otp,"username",username,"ip",ip,"deviceId",deviceId));
    }
}
