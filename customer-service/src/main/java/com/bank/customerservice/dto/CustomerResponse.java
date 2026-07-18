package com.bank.customerservice.dto;

import com.bank.customerservice.enums.CustomerStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerResponse {

    private Long id;

    private String name;

    private String email;

    private String phoneNumber;

    private CustomerStatus status;



}
