package com.microservice.order_ms.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Getter
@Setter
public class OrderResponseServiceDto {

    private Long id;
    private Long userId;
    private String userName;
    private String status;
    private List<OrderDetailResponseServiceDto> items;
}
