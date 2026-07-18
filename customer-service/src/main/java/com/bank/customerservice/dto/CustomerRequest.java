package com.bank.customerservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequest {

    @NotBlank(message = "Name is required")
    private  String name;

    @NotBlank(message = "phone is require")
    private String phoneNumber;

    @Email(message = "invalid email")
    private String email;
}
