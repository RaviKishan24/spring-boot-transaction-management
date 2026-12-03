package com.Transactions.TransactionDemo.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@NoArgsConstructor

public class TransferRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;
     private Long fromAccountId;
     private  Long toAccountId;
     private  BigDecimal amount;
     private LocalDateTime transferAt;

    public TransferRecord(Long fromAccountId, Long toAccountId, BigDecimal amount, LocalDateTime transferAt) {
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.transferAt = transferAt;
    }
}
