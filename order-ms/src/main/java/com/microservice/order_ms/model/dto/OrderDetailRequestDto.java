package com.microservice.order_ms.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderDetailRequestDto {

    private Long productId;
    private int quantity;
    private BigDecimal unitPrice;
}
