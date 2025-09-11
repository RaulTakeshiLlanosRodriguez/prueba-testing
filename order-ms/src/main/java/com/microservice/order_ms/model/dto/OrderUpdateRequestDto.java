package com.microservice.order_ms.model.dto;

import com.microservice.order_ms.model.entity.OrderStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderUpdateRequestDto {

    private Long userId;
    private OrderStatus orderStatus;
    private List<OrderDetailRequestDto> items;
}
