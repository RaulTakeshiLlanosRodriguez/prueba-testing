package com.microservice.order_ms.service;

import com.microservice.order_ms.model.entity.Order;

import java.util.List;

public interface OrderService {
    Order create(Order request);
    Order getById(Long id);
    List<Order> listByUser(Long userId);
    List<Order> findAll();              // ← nuevo
    Order update(Long id, Order data);
}
