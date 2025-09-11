package com.microservice.order_ms.controller;

import com.microservice.order_ms.mapper.OrderMapper;
import com.microservice.order_ms.model.dto.OrderDto;
import com.microservice.order_ms.model.dto.OrderRequestDto;
import com.microservice.order_ms.model.dto.OrderResponseServiceDto;
import com.microservice.order_ms.model.dto.OrderUpdateRequestDto;
import com.microservice.order_ms.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /*
    @GetMapping
    public ResponseEntity<List<OrderDto>> findAll(){
        return ResponseEntity.ok(OrderMapper.INSTANCE.orderstoOrderDtos(orderService.findAll()));
    }

    @PostMapping
    public ResponseEntity<OrderDto> create(@Valid @RequestBody OrderRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(OrderMapper.INSTANCE.ordertoOrderDto(orderService.create(OrderMapper.INSTANCE.toEntity(requestDto))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(OrderMapper.INSTANCE.ordertoOrderDto(orderService.getById(id)));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderDto>> findByUserId(@PathVariable Long userId){
        return ResponseEntity.ok(OrderMapper.INSTANCE.orderstoOrderDtos(orderService.listByUser(userId)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderDto> update(@Valid @RequestBody OrderUpdateRequestDto requestDto, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.CREATED).body(OrderMapper.INSTANCE.ordertoOrderDto(orderService.update(id, OrderMapper.INSTANCE.toEntity(requestDto))));
    }*/

    @GetMapping
    public ResponseEntity<List<OrderResponseServiceDto>> findAll(){
        return ResponseEntity.ok(orderService.findAll());
    }

    @PostMapping
    public ResponseEntity<OrderResponseServiceDto> create(@Valid @RequestBody OrderRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.create(OrderMapper.INSTANCE.toEntity(requestDto)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseServiceDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(orderService.getById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseServiceDto>> findByUserId(@PathVariable Long userId){
        return ResponseEntity.ok(orderService.listByUser(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderResponseServiceDto> update(@Valid @RequestBody OrderUpdateRequestDto requestDto, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.update(id, OrderMapper.INSTANCE.toEntity(requestDto)));
    }
}
