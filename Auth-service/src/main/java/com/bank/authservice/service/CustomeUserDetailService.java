package com.bank.authservice.service;

import com.bank.authservice.domain.User;
import com.bank.authservice.respository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class CustomeUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User  user=userRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User Not Found"));
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.getRoles()
                        .stream()
                        .flatMap(role -> Stream.concat(
                                Stream.of(new SimpleGrantedAuthority(role.getName())),
                                role.getPermissions()
                                        .stream()
                                        .map(permission -> new SimpleGrantedAuthority(permission.getName()))
                        ))
                        .toList()
        );
    }
}
