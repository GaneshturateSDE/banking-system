package com.bank.authservice.config;

import com.bank.authservice.service.CustomeUserDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
public class SecurityBeanConfig {
  private  final CustomeUserDetailService customeUserDetailService;
    @Bean
    public PasswordEncoder passwordEncoder(){
        return  new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http,PasswordEncoder passwordEncoder){
        AuthenticationManagerBuilder managerBuilder=http.getSharedObject(AuthenticationManagerBuilder.class);

        managerBuilder.userDetailsService(customeUserDetailService).passwordEncoder(passwordEncoder);
        return managerBuilder.build();
    }

    @Bean
    @Order(2)
    SecurityFilterChain defaulSecurityFilterChain(HttpSecurity http) {
        http.authorizeHttpRequests(auth->auth.requestMatchers("/user/register","/auth/**").permitAll().anyRequest().authenticated()).csrf(csrf->csrf.disable());

        return http.build();
    }

}
