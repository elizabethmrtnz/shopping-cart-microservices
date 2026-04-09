package com.shopping.service;


import com.shopping.dto.PaymentRequestDto;
import com.shopping.dto.PaymentResponseDto;

public interface PaymentService {

    PaymentResponseDto processPayment(PaymentRequestDto request);
}