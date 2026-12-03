package com.Transactions.TransactionDemo.repository;

import com.Transactions.TransactionDemo.entity.TransferRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransferRecordRepository extends JpaRepository<TransferRecord,Long> {
}
