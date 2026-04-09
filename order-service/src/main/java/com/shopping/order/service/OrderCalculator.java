package com.shopping.order.service;

import com.shopping.order.dto.OrderItemRequestDto;
import com.shopping.order.dto.ProductDto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class OrderCalculator {

    public BigDecimal calculateSubtotal(ProductDto product, OrderItemRequestDto item) {
        return product.getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()));
    }
}