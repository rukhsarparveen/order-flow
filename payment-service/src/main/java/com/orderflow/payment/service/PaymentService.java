package com.orderflow.payment.service;

import com.orderflow.common.events.*;
import com.orderflow.common.kafka.KafkaTopics;
import com.orderflow.payment.model.Payment;
import com.orderflow.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    private final Random random = new Random();

    @Transactional
    public void processPayment(PaymentRequestEvent event) {

        boolean success = random.nextInt(100) < 70; // 70% success rate

        Payment payment = Payment.builder()
                .id(UUID.randomUUID())
                .orderId(event.getOrderId())
                .status(success ? "SUCCESS" : "FAILED")
                .createdAt(Instant.now())
                .build();

        paymentRepository.save(payment);

        if (success) {
            kafkaTemplate.send(KafkaTopics.PAYMENT_EVENTS,
                    new PaymentSuccessEvent(
                            event.getOrderId(),
                            event.getProductId(),
                            event.getQuantity()
                    ));
        } else {
            kafkaTemplate.send(KafkaTopics.PAYMENT_EVENTS,
                    new PaymentFailedEvent(
                            event.getOrderId(),
                            event.getProductId(),
                            event.getQuantity()
                    ));
        }
    }
}