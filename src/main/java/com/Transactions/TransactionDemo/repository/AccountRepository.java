package com.Transactions.TransactionDemo.repository;

import com.Transactions.TransactionDemo.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {



}
