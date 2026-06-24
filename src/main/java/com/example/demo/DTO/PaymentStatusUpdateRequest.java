package com.example.demo.DTO;

import com.example.demo.enums.PaymentStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PaymentStatusUpdateRequest {
	@NotNull
	private PaymentStatus paymentStatus;

}
