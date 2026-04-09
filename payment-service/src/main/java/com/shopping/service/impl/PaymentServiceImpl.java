package com.shopping.service.impl;


import com.shopping.common.exception.BusinessException;
import com.shopping.dto.PaymentRequestDto;
import com.shopping.dto.PaymentResponseDto;
import com.shopping.service.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    @Override
    public PaymentResponseDto processPayment(PaymentRequestDto request) {

        validate(request);

        log.info("[PaymentService] Processing payment for order {}", request.getOrderId());

        boolean approved = simulatePayment(request.getAmount());
        if (!approved) {
            log.warn("[PaymentService] Payment rejected for order {}", request.getOrderId());
            return PaymentResponseDto.builder()
                    .status("REJECTED")
                    .transactionId(null)
                    .build();
        }

        String transactionId = UUID.randomUUID().toString();

        log.info("[PaymentService] Payment approved. TX={}", transactionId);

        return PaymentResponseDto.builder()
                .status("APPROVED")
                .transactionId(transactionId)
                .build();
    }


    private void validate(PaymentRequestDto request) {

        if (request.getOrderId() == null) {
            throw new BusinessException(
                    "ORDER_ID_REQUIRED",
                    "OrderId is required"
            );
        }

        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException(
                    "INVALID_AMOUNT",
                    "Amount must be greater than zero"
            );
        }
    }

    private boolean simulatePayment(BigDecimal amount) {


        if (amount.compareTo(new BigDecimal("2000")) > 0) {
            return false;
        }

        return true;
    }
}
