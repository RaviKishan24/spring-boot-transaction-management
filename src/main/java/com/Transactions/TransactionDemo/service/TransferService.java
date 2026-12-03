package com.Transactions.TransactionDemo.service;


import com.Transactions.TransactionDemo.entity.Account;
import com.Transactions.TransactionDemo.entity.TransferRecord;
import com.Transactions.TransactionDemo.repository.AccountRepository;
import com.Transactions.TransactionDemo.repository.TransferRecordRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class TransferService {

    private AccountRepository accountRepository;
    private TransferRecordRepository transferRecordRepository;

    public TransferService(AccountRepository accountRepository, TransferRecordRepository transferRecordRepository) {
        this.accountRepository = accountRepository;
        this.transferRecordRepository = transferRecordRepository;
    }

    @Transactional
    public void trasfer(Long fromTransferId, Long toTransferId, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        // you can write this, This is cleaner because you don't need to write isEmpty() and .get() separately.
        // Account from = accountRepository.findById(fromTransferId).orElseThrow(() -> new RuntimeException("From Account Not Found"));
        // Account to = accountRepository.findById(toTransferId).orElseThrow(() -> new RuntimeException("To Account Not Found"));

        Optional<Account> fromAccount = accountRepository.findById(fromTransferId);
        Optional<Account> toAccount = accountRepository.findById(toTransferId);

        if (fromAccount.isEmpty()) {
            throw new RuntimeException("Sender Account Not Found");
        }
        if (toAccount.isEmpty()) {
            throw new RuntimeException("Receiver Account Not Found");
        }

        Account from = fromAccount.get();
        Account to = toAccount.get();

        from.debitAccount(amount);
        to.creditAccount(amount);

        TransferRecord newtransferRecord=new TransferRecord(fromTransferId,toTransferId,amount,LocalDateTime.now());
        transferRecordRepository.save(newtransferRecord);


    }
}
