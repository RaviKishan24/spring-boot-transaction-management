package com.Transactions.TransactionDemo.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class PaymentAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private BigDecimal amount;
    private  long orderId;
    private  Boolean paymentSuccess;

    public PaymentAudit(BigDecimal amount, long orderId, Boolean paymentSuccess) {
        this.amount = amount;
        this.orderId = orderId;
        this.paymentSuccess = paymentSuccess;
    }
}
