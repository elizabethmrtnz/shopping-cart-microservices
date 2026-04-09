package com.shopping.order.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequestDto {

    private Long orderId;
    private BigDecimal amount;
    private String method;
}