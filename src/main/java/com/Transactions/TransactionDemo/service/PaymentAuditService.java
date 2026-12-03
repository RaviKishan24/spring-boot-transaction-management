package com.Transactions.TransactionDemo.service;


import com.Transactions.TransactionDemo.entity.Order;
import com.Transactions.TransactionDemo.entity.PaymentAudit;
import com.Transactions.TransactionDemo.repository.PaymentAuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentAuditService {

    private PaymentAuditRepository paymentAuditRepository;

    @Transactional(
            propagation = Propagation.REQUIRED,
            // required means if any transaction exist then used their properties not own
            // (like placeOrder call the createPaymentAudit then use the properties of placeOrder )
            isolation = Isolation.SERIALIZABLE,
            timeout = 5
    )
    public void createPaymentAudit(Order order) {
        paymentAuditRepository.save(new PaymentAudit(order.getAmount(), order.getId(), true));

    }

}
