package com.microservice.composition_order.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderDto {

    private Long id;
    private Long userId;
    private String userName;
    private String status;
    private List<OrderDetailDto> items;
}
