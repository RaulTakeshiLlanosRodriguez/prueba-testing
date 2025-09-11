package com.microservice.order_ms.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderRequestDto {

    private Long userId;
    private List<OrderDetailRequestDto> items;
}
