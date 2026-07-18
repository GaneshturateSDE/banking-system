package com.bank.authservice.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;

import java.time.Duration;
import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class ClientConfig {

    private final PasswordEncoder passwordEncoder;

    @Bean
    public RegisteredClientRepository registeredClientRepository(){
       RegisteredClient bankingClient= RegisteredClient.withId(UUID.randomUUID().toString())
               .clientId("api-gateway")
               .clientSecret(passwordEncoder.encode("secret1234"))
               .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
               .clientAuthenticationMethod(
                ClientAuthenticationMethod.CLIENT_SECRET_BASIC
        )
               .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
               .redirectUri(
                       "http://127.0.0.1:8081/login/oauth2/code/api-gateway"
               )

               .scope(OidcScopes.OPENID)
               .scope(OidcScopes.PROFILE)
               .scope("accounts.read")

               .clientSettings(
                       ClientSettings.builder()
                               .requireAuthorizationConsent(true)
                               .build()
               )

               .tokenSettings(TokenSettings.builder().accessTokenTimeToLive(Duration.ofMinutes(30))
                       .build()).build();

        return new InMemoryRegisteredClientRepository(bankingClient);
    }
}
