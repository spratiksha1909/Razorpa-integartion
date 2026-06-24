package com.example.demo.Service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.demo.Client.InventoryClient;
import com.example.demo.Client.OrderClient;
import com.example.demo.Model.Payment;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.enums.PaymentStatus;
import com.razorpay.Utils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class RazorpayWebhookService {

	private final PaymentRepository paymentRepo;
	private final OrderClient orderClient;
	private final InventoryClient inventoryClient;

	@Value("${razorpay.webhook-secret}")
	         private String webhookSecret;

public void processWebhook(String signature, String payload) {
		verifySignature(signature, payload);
		
		JSONObject event = new JSONObject(payload);
		String eventType = event.getString("event");
		log.info("Received Razorpay Webhook event: {}", eventType);

		switch (eventType) {
			case "payment.captured":
				handlePaymentSuccess(event);
				break;
			case "payment.failed":
				handlePaymentFailure(event);
				break;
			default:
				log.warn("Unhandled razorpay event: {}", eventType);
		}
	}

private void verifySignature(String signature, String payload) {
		try {
			Utils.verifyWebhookSignature(payload, signature, webhookSecret);
		} catch (Exception e) {
			log.error("Invalid Razorpay Webhook signature", e);
			throw new SecurityException("Invalid Razorpay webhook signature");
		}
	}
// this method after payment success msg work and set the razorpay id 
private void handlePaymentSuccess(JSONObject event) {
		JSONObject paymentEntity = extractPaymentEntity(event);
		String razorpayOrderId = paymentEntity.getString("order_id");
		String razorpayPaymentId = paymentEntity.getString("id");

		log.info("Processing successful payment for Razorpay Order ID: {}", razorpayOrderId);

		Payment payment = paymentRepo.findByTransactionId(razorpayOrderId)
				.orElseThrow(() -> new RuntimeException("Payment record not found for transaction: " + razorpayOrderId));
		
		payment.setPaymentStatus(PaymentStatus.SUCCESS);
		payment.setGatewayPaymentId(razorpayPaymentId);
		paymentRepo.save(payment); 
		//****figine client call but order-service project not create so that line comment out****
		//orderClient.confirmOrder(payment.getOrderId());
		//inventoryClient.commitInventory(payment.getOrderId());
	}

private void handlePaymentFailure(JSONObject event) {
	// this method remove the orderid rollback perform
		JSONObject paymentEntity = extractPaymentEntity(event);
		String razorpayOrderId = paymentEntity.getString("order_id");

		log.error("Processing failed payment for Razorpay Order ID: {}", razorpayOrderId);

		Payment payment = paymentRepo.findByTransactionId(razorpayOrderId)
				.orElseThrow(() -> new RuntimeException("Payment record not found for transaction: " + razorpayOrderId));
		//and payment faild status display
		payment.setPaymentStatus(PaymentStatus.FAILD);
		//paymentRepo.save(payment);
		//inventoryClient.rollbackInventory(payment.getOrderId());
		//orderClient.failOrder(payment.getOrderId());
	}

	private JSONObject extractPaymentEntity(JSONObject event) {
		return event.getJSONObject("payload")
				    .getJSONObject("payment")
				    .getJSONObject("entity");
	}
}