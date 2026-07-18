package com.bank.customerservice.repository;

import com.bank.customerservice.entitys.KycDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KycRepository extends JpaRepository<KycDetail,Long> {

     Optional<KycDetail> findByCustomerId(Long CustomerId);
}
