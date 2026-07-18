package com.bank.authservice.config;

import com.bank.authservice.domain.User;
import com.bank.authservice.respository.UserRepository;
import com.bank.authservice.security.OtpAuthenticationConverter;
import com.bank.authservice.security.OtpAuthenticationProvider;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.OAuth2Token;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.security.oauth2.server.authorization.token.*;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@Configuration
public class AuthorizationServerConfig {

    @Bean
    @Order(1)
    SecurityFilterChain authorizationServerSecurityFilterChain(
            HttpSecurity http, OtpAuthenticationConverter otpConverter, OtpAuthenticationProvider otpProvider)  {

        OAuth2AuthorizationServerConfigurer authorizationServerConfigurer =
                new OAuth2AuthorizationServerConfigurer();

        http
                .securityMatcher(
                        authorizationServerConfigurer.getEndpointsMatcher()
                )
                .with(
                        authorizationServerConfigurer,
                        authorizationServer -> authorizationServer
                                .tokenEndpoint(token-> token.accessTokenRequestConverter(otpConverter).authenticationProvider(otpProvider))
                );


        return http.build();
    }


    @Bean
    public OAuth2TokenGenerator<? extends OAuth2Token> tokenGenerator(JWKSource<SecurityContext> jwkSource,
                                                                      OAuth2TokenCustomizer<JwtEncodingContext> customizer){
        JwtGenerator jwtGenerator = new JwtGenerator(new NimbusJwtEncoder(jwkSource));
        jwtGenerator.setJwtCustomizer(customizer);
        return new DelegatingOAuth2TokenGenerator(jwtGenerator, new OAuth2AccessTokenGenerator());
    }
    @Bean
    public OAuth2TokenCustomizer<JwtEncodingContext> tokenCostomizer(UserRepository userRepository){
        return context -> {
            if(OAuth2TokenType.ACCESS_TOKEN.equals(context.getTokenType())) {
                Authentication principal =  context.getPrincipal();
                if(principal.getPrincipal() instanceof UserDetails user) {
                    User dbUser =  userRepository.findByUsername(user.getUsername()).orElseThrow(()-> new RuntimeException("User not found"));
                    context.getClaims().claim("userId", dbUser.getId());
                    List<String> authorities = user.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
                    context.getClaims().claim("authorities", authorities);
                }
            }
        };
    }


}
