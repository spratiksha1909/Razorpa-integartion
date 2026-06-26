package com.example.demo.Service;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.GatwayOrderResponse;
import com.example.demo.exception.GlobalExceptionHandler;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;
import org.json.JSONObject;

@Service
@RequiredArgsConstructor
public class RazorpaymentGatway implements PaymentGatway {
	
	private final GlobalExceptionHandler globalExceptionHandler;
	private final RazorpayClient razorpayClient;
	
	// Razorpay Payment Order Created  
    @Override
    // create order method to call in paymentserviceimpl
	public GatwayOrderResponse createOrder(String OrderId, BigDecimal amount, String currency) {
		try {
			JSONObject options = new JSONObject();
			options.put("amount", amount.multiply(BigDecimal.valueOf(100)).intValue());
			options.put("currency", currency != null ? currency : "INR");
			options.put("receipt", OrderId);
			options.put("payment_capture", 1);
			Order razorpayOrder = razorpayClient.orders.create(options);
			GatwayOrderResponse response = new GatwayOrderResponse();
			response.setOrderId(razorpayOrder.get("id").toString());
			response.setAmount(amount);
			response.setCurrency(currency);
			return response;
		} catch (RazorpayException e) {
			throw new RuntimeException("Razorpay order creation failed", e);
		}
	}
}