package com.shopping.order.dto;


import lombok.Data;

@Data
public class PaymentResponseDto {

    private String status;
    private String transactionId;
}
