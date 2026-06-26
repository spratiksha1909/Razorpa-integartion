package com.example.demo.Service;

import java.util.UUID;
import org.springframework.stereotype.Service;
import com.example.demo.DTO.PaymentResponse;
import com.example.demo.DTO.PaymentStatusUpdateRequest;
import com.example.demo.DTO.RequestPayment;
import com.example.demo.Model.Payment;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.enums.PaymentStatus;

// 🚀 नवीन इम्पॉर्ट्स जोडले आहेत
import com.example.demo.DTO.GatwayOrderResponse; 
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceimpl implements PaymentService {

    private final PaymentRepository paymentRepo;
    private final RazorpaymentGatway razorpayGatway; 

    @Override
    // to create new object and save db
    public PaymentResponse createPayment(RequestPayment request) {

        //razorpay actual call to create 
        GatwayOrderResponse rzpOrderResponse = razorpayGatway.createOrder(
                request.getOrderId(), 
                request.getAmount(), 
                "INR"
        );

        String transactionId = UUID.randomUUID().toString();

        Payment payment = Payment.builder()
                .orderId(rzpOrderResponse.getOrderId()) 
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .transactionId(transactionId)
                .paymentStatus(PaymentStatus.PENDING)
                .build();

        Payment savedPayment = paymentRepo.save(payment);

        return toResponse(savedPayment);
    }

    @Override
    public PaymentResponse getPaymentByOrderId(String orderId) {
        Payment payment = paymentRepo.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found for Order ID: " + orderId));
        return toResponse(payment);
    }

    @Override
    public PaymentResponse updateStatusCode(Long paymentId, PaymentStatusUpdateRequest request) {
        Payment payment = paymentRepo.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found with ID: " + paymentId));

        payment.setPaymentStatus(request.getPaymentStatus());
        Payment updatedPayment = paymentRepo.save(payment);

        return toResponse(updatedPayment);
    }

    private PaymentResponse toResponse(Payment payment) {
        return PaymentResponse.builder()
                .paymentId(payment.getId())
                .orderId(payment.getOrderId()) 
                .amount(payment.getAmount())
                .transactionId(payment.getTransactionId())
                .paymentStatus(payment.getPaymentStatus())
                .build();
    }
}