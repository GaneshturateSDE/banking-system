package com.bank.customerservice.dto;

import com.bank.customerservice.entitys.Customer;
import com.bank.customerservice.enums.KycStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class KycDetailResponse {

    private Long id;

    private String  panNumber;

    private  String aadharNumber;


    private KycStatus status;


    private Customer customer;
}
