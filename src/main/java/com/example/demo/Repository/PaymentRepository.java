package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
	 Optional<Payment> findByOrderId(String orderId);

	 Optional<Payment> findByTransactionId(String transactionId);
}	

