package com.microservice.order_ms.service;

import com.microservice.order_ms.exception.ResourceNotFoundException;
import com.microservice.order_ms.model.entity.Order;
import com.microservice.order_ms.model.entity.OrderStatus;
import com.microservice.order_ms.repository.OrderDetailRepository;
import com.microservice.order_ms.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Override
    public Order create(Order request) {

        request.setFechaRegistro(LocalDateTime.now());
        request.setOrderStatus(OrderStatus.PENDIENTE);

        Order orderSaved = orderRepository.save(request);

        request.getDetails().forEach(d -> {
            d.setOrder(orderSaved);
        });
        orderDetailRepository.saveAll(request.getDetails());


        return this.getById(orderSaved.getId());
    }

    @Override
    public Order getById(Long id) {
        return orderRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order" , id));
    }

    @Override
    public List<Order> listByUser(Long userId) {
        return orderRepository.findByUserIdOrderByFechaRegistroDesc(userId);
    }

    @Override
    public List<Order> findAll() {
        return orderRepository.findAllWithDetails();
    }

    @Override
    public Order update(Long id, Order data) {

        Order orderExists = this.getById(id);

        orderExists.setOrderStatus(data.getOrderStatus());
        orderExists.setUserId(data.getUserId());

        orderExists.getDetails().clear();

        data.getDetails().forEach(d -> {
            d.setOrder(orderExists);
            orderExists.getDetails().add(d);
        });

        Order orderUpdated = orderRepository.save(orderExists);

        return this.getById(orderUpdated.getId());
    }
}
