package com.bank.authservice.respository;

import com.bank.authservice.audit.LoginAuditEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginAuditRepository extends JpaRepository<LoginAuditEntity,Long> {
}
