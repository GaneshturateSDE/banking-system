package com.bank.authservice.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "oauth_clients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(name = "client_id")
    private  String clientId;

    @Column(name = "client_secret")
    private  String ClientSecret;

    private String scope;

    private  boolean active;
}
