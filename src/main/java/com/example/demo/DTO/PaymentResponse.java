package com.example.demo.DTO;

import java.math.BigDecimal;

import com.example.demo.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder   // ✅ This is the key annotation
public class PaymentResponse {
    private Long paymentId;
    private String orderId;
    private BigDecimal amount;
    private PaymentStatus paymentStatus;
    private String transactionId; // fixed typo
}
