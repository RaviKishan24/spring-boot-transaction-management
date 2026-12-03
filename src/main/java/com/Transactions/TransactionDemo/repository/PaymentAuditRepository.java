package com.Transactions.TransactionDemo.repository;


import com.Transactions.TransactionDemo.entity.PaymentAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentAuditRepository extends JpaRepository<PaymentAudit, Long> {
}
