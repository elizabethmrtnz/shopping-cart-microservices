package com.shopping.order.service;

import com.shopping.order.dto.PaymentRequestDto;
import com.shopping.order.dto.PaymentResponseDto;

public interface PaymentServiceClient {

    PaymentResponseDto processPayment(PaymentRequestDto request);
}
