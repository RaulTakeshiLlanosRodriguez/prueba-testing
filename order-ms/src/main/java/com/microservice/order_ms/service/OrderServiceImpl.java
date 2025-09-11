package com.microservice.order_ms.service;

import com.microservice.order_ms.client.ProductClient;
import com.microservice.order_ms.client.UserClient;
import com.microservice.order_ms.exception.ResourceNotFoundException;
import com.microservice.order_ms.http.ProductResponseDto;
import com.microservice.order_ms.http.UserResponseDto;
import com.microservice.order_ms.model.dto.OrderDetailResponseServiceDto;
import com.microservice.order_ms.model.dto.OrderResponseServiceDto;
import com.microservice.order_ms.model.entity.Order;
import com.microservice.order_ms.model.entity.OrderStatus;
import com.microservice.order_ms.repository.OrderDetailRepository;
import com.microservice.order_ms.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Autowired
    private ProductClient productClient;

    @Autowired
    private UserClient userClient;

    @Override
    public OrderResponseServiceDto create(Order request) {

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
    public OrderResponseServiceDto getById(Long id) {

        return mapToResponse(fetchOrderWithDetails(id));

    }

    @Override
    public List<OrderResponseServiceDto> listByUser(Long userId) {
        List<Order> orders = orderRepository.findByUserIdOrderByFechaRegistroDesc(userId);
        return orders.stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<OrderResponseServiceDto> findAll() {

        List<Order> orders = orderRepository.findAllWithDetails();
        return orders.stream().map(this::mapToResponse).toList();
    }

    @Override
    public OrderResponseServiceDto update(Long id, Order data) {

        Order orderExists = fetchOrderWithDetails(id);

        orderExists.setOrderStatus(data.getOrderStatus());
        orderExists.setUserId(data.getUserId());

        orderExists.getDetails().clear();

        data.getDetails().forEach(d -> {
            d.setOrder(orderExists);
            orderExists.getDetails().add(d);
        });

        Order orderUpdated = orderRepository.save(orderExists);

        return mapToResponse(fetchOrderWithDetails(orderUpdated.getId()));
    }

    private Order fetchOrderWithDetails(Long id) {
        return orderRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", id));
    }
    private OrderResponseServiceDto mapToResponse(Order order) {
        UserResponseDto userResponseDto = userClient.getUserById(order.getUserId());

        var items = order.getDetails().stream().map(d -> {
            ProductResponseDto productResponseDto = productClient.findById(d.getProductId());

            return OrderDetailResponseServiceDto.builder()
                    .productId(productResponseDto.getId())
                    .productName(productResponseDto.getName())
                    .quantity(d.getQuantity())
                    .unitPrice(d.getUnitPrice())
                    .id(d.getId()).build();
        }).collect(Collectors.toList());

        return OrderResponseServiceDto.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .userName(userResponseDto.getName())
                .status(order.getOrderStatus().toString())
                .items(items)
                .build();
    }
}
