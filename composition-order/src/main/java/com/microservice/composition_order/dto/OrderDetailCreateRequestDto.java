package com.microservice.composition_order.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderDetailCreateRequestDto {

    private Long productId;
    private int quantity;
    private BigDecimal unitPrice;
}
