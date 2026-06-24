package com.example.demo.Service;

import java.math.BigDecimal;

import com.example.demo.DTO.GatwayOrderResponse;

public interface PaymentGatway
{
GatwayOrderResponse createOrder(String OrderId,BigDecimal amount,String currency);

}
