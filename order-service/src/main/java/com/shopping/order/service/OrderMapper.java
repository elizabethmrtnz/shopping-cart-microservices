package com.shopping.order.service;

import com.shopping.order.dto.*;
import com.shopping.order.entity.Order;
import com.shopping.order.entity.OrderItem;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public OrderResponseDto toResponse(Order order, List<OrderItem> items) {

        List<OrderItemResponseDto> itemDtos = items.stream()
                .map(i -> OrderItemResponseDto.builder()
                        .productId(i.getProductId())
                        .quantity(i.getQuantity())
                        .price(i.getPrice())
                        .build())
                .toList();

        return OrderResponseDto.builder()
                .orderId(order.getId())
                .customerId(order.getCustomerId())
                .status(order.getStatus().name())
                .totalAmount(order.getTotalAmount())
                .createdAt(order.getCreatedAt())
                .items(itemDtos)
                .build();
    }
}