package com.bank.customerservice.entitys;

import com.bank.customerservice.enums.KycStatus;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

@Entity
@Table(name = "kyc_details")
@Data
@Builder
public class KycDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String  panNumber;

    private  String aadharNumber;

    @Enumerated(EnumType.STRING)
    private KycStatus status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;


    public KycDetail() {

    }
}
