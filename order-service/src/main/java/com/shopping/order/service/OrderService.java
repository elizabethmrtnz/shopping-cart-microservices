package com.shopping.order.service;


import com.shopping.common.exception.BusinessException;
import com.shopping.order.dto.*;
import com.shopping.order.entity.Order;
import com.shopping.order.entity.OrderItem;
import com.shopping.order.enums.OrderStatus;
import com.shopping.order.repository.OrderItemRepository;
import com.shopping.order.repository.OrderRepository;
import com.shopping.order.service.validator.OrderStatusValidator;
import com.shopping.order.service.validator.OrderValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository itemRepository;
    private final ProductServiceClient productService;
    private final OrderValidator validator;
    private final OrderCalculator calculator;
    private final OrderMapper mapper;
    private final PaymentServiceClient paymentService;
    private final OrderStatusValidator statusValidator;

    public OrderResponseDto createOrder(OrderRequestDto request) {

        validator.validate(request);

        BigDecimal total = BigDecimal.ZERO;
        List<OrderItem> items = new ArrayList<>();



        for (var item : request.getItems()) {

            ProductDto product = productService.getProduct(item.getProductId());
            System.out.println("PRODUCT: " + product);

            BigDecimal subtotal = calculator.calculateSubtotal(product, item);
            total = total.add(subtotal);

            items.add(
                    OrderItem.builder()
                            .productId(item.getProductId())
                            .quantity(item.getQuantity())
                            .price(product.getPrice())
                            .build()
            );

        }

        Order order = Order.builder()
                .customerId(request.getCustomerId())
                .status(OrderStatus.CREATED)
                .totalAmount(total)
                .createdAt(LocalDateTime.now())
                .build();

        orderRepository.save(order);

        items.forEach(i -> i.setOrderId(order.getId()));
        itemRepository.saveAll(items);

        return mapper.toResponse(order, items);
    }

    public OrderResponseDto getOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow();

        List<OrderItem> items = itemRepository.findByOrderId(order.getId());

        return mapper.toResponse(order, items);
    }

    public OrderResponseDto payOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        statusValidator.validatePayment(order.getStatus());

        PaymentRequestDto request = new PaymentRequestDto();
        request.setOrderId(order.getId());
        request.setAmount(order.getTotalAmount());
        request.setMethod("CREDIT_CARD");

        PaymentResponseDto response = paymentService.processPayment(request);

        if ("APPROVED".equalsIgnoreCase(response.getStatus())) {
            order.setStatus(OrderStatus.PAID);
            orderRepository.save(order);
        } else {
            throw new BusinessException(
                    "PAYMENT_REJECTED",
                    "Payment was rejected by payment service"
            );
        }

        List<OrderItem> items = itemRepository.findByOrderId(order.getId());

        return mapper.toResponse(order, items);
    }

    public OrderResponseDto cancelOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        statusValidator.validateCancellation(order.getStatus());

        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);

        List<OrderItem> items = itemRepository.findByOrderId(order.getId());

        return mapper.toResponse(order, items);
    }
}