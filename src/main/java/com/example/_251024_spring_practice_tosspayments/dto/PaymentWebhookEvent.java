package com.example._251024_spring_practice_tosspayments.dto;

import lombok.Data;

import java.time.Instant;

@Data
public class PaymentWebhookEvent {
    private String eventType;
    private Instant createdAt;
    private PaymentWebhookData data;
}
