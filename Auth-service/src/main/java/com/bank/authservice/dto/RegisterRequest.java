package com.bank.authservice.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {


    private String username;
    private String phoneNumber;
    private String email;

    private  String password;

    private String branchId;
    private  String employeeCode;
    private boolean enabled=true;


}
