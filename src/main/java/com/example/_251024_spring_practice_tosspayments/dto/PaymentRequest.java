package com.example._251024_spring_practice_tosspayments.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequest {
    private BigDecimal amount;
    private String orderName;
}
