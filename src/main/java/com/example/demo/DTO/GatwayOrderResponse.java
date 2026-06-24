package com.example.demo.DTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GatwayOrderResponse {
	private String OrderId;
	private String currency;
    private BigDecimal amount;
    private String Status;
    private String gatwayName;

}
