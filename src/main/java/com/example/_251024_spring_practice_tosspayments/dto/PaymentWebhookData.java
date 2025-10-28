package com.example._251024_spring_practice_tosspayments.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class PaymentWebhookData {
    private String paymentKey;
    private String orderId;
    private String status;
    private Integer totalAmount;
    private String method;
}
