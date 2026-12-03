package com.Transactions.TransactionDemo.service;

import com.Transactions.TransactionDemo.entity.Order;
import com.Transactions.TransactionDemo.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;


@Service
public class OrderService {
    private OrderRepository orderRepository;
    private PaymentAuditService paymentAuditService;

    public OrderService(OrderRepository orderRepository, PaymentAuditService paymentAuditService) {
        this.orderRepository = orderRepository;
        this.paymentAuditService = paymentAuditService;
    }

    @Transactional(
            isolation = Isolation.READ_COMMITTED,
            timeout = 30
    )
    public void placeOrder(Order order) {
        orderRepository.save(order);
        paymentAuditService.createPaymentAudit(order);

    }
}
