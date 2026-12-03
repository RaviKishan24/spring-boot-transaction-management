package com.Transactions.TransactionDemo.controller;


import com.Transactions.TransactionDemo.entity.TransferRecord;
import com.Transactions.TransactionDemo.service.TransferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transfer")
public class TransferContoller {

    private TransferService transferService;

    public TransferContoller(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping()
    public ResponseEntity<String> transferAmount(@RequestBody TransferRecord transferRecord) {
        transferService.trasfer(transferRecord.getFromAccountId(), transferRecord.getToAccountId(), transferRecord.getAmount());
        return ResponseEntity.ok("Tansfer Done !!");

    }
}
