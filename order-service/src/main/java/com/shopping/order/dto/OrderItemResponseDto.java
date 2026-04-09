package com.shopping.order.dto;


import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class OrderItemResponseDto {

    private Long productId;
    private Integer quantity;
    private BigDecimal price;
}