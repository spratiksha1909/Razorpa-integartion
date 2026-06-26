package com.example.demo.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.PaymentResponse;
import com.example.demo.DTO.PaymentStatusUpdateRequest;
import com.example.demo.DTO.RequestPayment;
import com.example.demo.Service.PaymentService;
import com.nimbusds.oauth2.sdk.Response;

//import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/payments")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class PaymentController {
	private final PaymentService paymentService;
	// create payment
	@PostMapping
	public ResponseEntity<PaymentResponse> createPayment(@RequestBody RequestPayment request){
		PaymentResponse response = paymentService.createPayment(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	//info retrieve
	@GetMapping("/order/{orderId}") 
	public ResponseEntity<PaymentResponse>getPaymentByorderId(@PathVariable String orderId){
	 PaymentResponse response= paymentService.getPaymentByOrderId(orderId);
	 return ResponseEntity.ok(response);
	}
	// payment success
	@PutMapping("/{paymentId}/status")
	public ResponseEntity<PaymentResponse> updatePatmentStatus(
	    @PathVariable Long paymentId, 
	    @RequestBody @Valid PaymentStatusUpdateRequest request
	) {	    PaymentResponse response = paymentService.updateStatusCode(paymentId, request);
	    return ResponseEntity.ok(response);
	}
	
	

}
