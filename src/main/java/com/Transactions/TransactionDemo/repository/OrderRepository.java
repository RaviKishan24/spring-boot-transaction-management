package com.Transactions.TransactionDemo.repository;

import com.Transactions.TransactionDemo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {

}
