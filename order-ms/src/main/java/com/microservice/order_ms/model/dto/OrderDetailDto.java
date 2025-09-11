package com.microservice.order_ms.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderDetailDto {

    private Long id;
    private Long productId;
    private int quantity;
    private BigDecimal unitPrice;
}
