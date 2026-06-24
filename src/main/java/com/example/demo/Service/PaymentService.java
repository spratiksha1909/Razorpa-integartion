package com.example.demo.Service;

import com.example.demo.DTO.PaymentResponse;
import com.example.demo.DTO.PaymentStatusUpdateRequest;
import com.example.demo.DTO.RequestPayment;

public interface PaymentService {
  PaymentResponse createPayment(RequestPayment request);
  PaymentResponse getPaymentByOrderId(String OrderId);
  PaymentResponse updateStatusCode(Long PaymentId,PaymentStatusUpdateRequest request);
  }
