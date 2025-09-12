package com.microservice.composition_order.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderCreateRequestDto {

    private Long userId;
    private List<OrderDetailCreateRequestDto> items;
}
