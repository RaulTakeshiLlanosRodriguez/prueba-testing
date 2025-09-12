package com.microservice.composition_order.controller;

import com.microservice.composition_order.dto.OrderCreateRequestDto;
import com.microservice.composition_order.dto.OrderDto;
import com.microservice.composition_order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compositions")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto> create(@RequestBody OrderCreateRequestDto orderCreateRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.save(orderCreateRequestDto));
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> findAll(){
        return ResponseEntity.ok(orderService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(orderService.findById(id));
    }
}
