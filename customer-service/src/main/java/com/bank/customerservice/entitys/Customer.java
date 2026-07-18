package com.bank.customerservice.entitys;

import com.bank.customerservice.enums.CustomerStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
@Data
@Builder

public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;

   @Column(unique = true)
    private  String phoneNumber;

    @Column(unique = true)
    private String email;

  private Long userId;

    private boolean isActive;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    private LocalDateTime createdAt;

    private  LocalDateTime updatedAt;

    private  String createdBy;






    public Customer() {

    }
}
