package com.shopping.order.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemRequestDto {

    @NotNull
    private Long productId;

    @NotNull
    private Integer quantity;
}