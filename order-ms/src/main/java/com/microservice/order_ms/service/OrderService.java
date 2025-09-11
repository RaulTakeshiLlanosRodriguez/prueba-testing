package com.microservice.order_ms.service;

import com.microservice.order_ms.model.dto.OrderResponseServiceDto;
import com.microservice.order_ms.model.entity.Order;

import java.util.List;

public interface OrderService {
    OrderResponseServiceDto create(Order request);
    OrderResponseServiceDto getById(Long id);
    List<OrderResponseServiceDto> listByUser(Long userId);
    List<OrderResponseServiceDto> findAll();              // ← nuevo
    OrderResponseServiceDto update(Long id, Order data);
}
