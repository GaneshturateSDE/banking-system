package com.bank.customerservice.dto;

import com.bank.customerservice.enums.KycStatus;
import lombok.Data;


@Data
public class KycDetailRequest {

    private String  panNumber;

    private  String aadharNumber;


    private KycStatus status;
}
