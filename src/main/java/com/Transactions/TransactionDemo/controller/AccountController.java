package com.Transactions.TransactionDemo.controller;

import com.Transactions.TransactionDemo.entity.Account;
import com.Transactions.TransactionDemo.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping()
    public ResponseEntity<String> createAccount(@RequestBody Account account){
      accountService.createAccount(account);
      return  ResponseEntity.ok("Accont creation done !!");


    }
}
