package com.bank.authservice.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "permission")
@Data
@Builder
@AllArgsConstructor
public class Permission {

    @Id
    private Long id;

    @Column(unique = true)
    private String name;

    public Permission() {

    }
}
