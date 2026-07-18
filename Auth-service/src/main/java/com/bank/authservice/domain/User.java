package com.bank.authservice.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(name = "user_name", unique = true,nullable = false)
    private String username;

    @Column(nullable = false)
    private  String password;

    private boolean enabled=true;

    @Column(name = "branch_id")
    private String branchId;

    @Column(name = "employee_code")
    private  String employeeCode;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_roles",joinColumns = @JoinColumn(name = "user_id"),inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles;

    @Column(name = "phone_number")
    private String phoneNumber;

    private String email;

    @Column(name = "account_non_locked")
    private boolean accountNonLocked  = true;

    @Column(name = "failed_attempts")
    private int failedAttempts;


    @Column(name = "lock_time")
    private LocalDateTime lockTime;
}
