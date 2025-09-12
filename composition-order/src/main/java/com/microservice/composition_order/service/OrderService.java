package com.microservice.composition_order.service;

import com.microservice.composition_order.dto.OrderCreateRequestDto;
import com.microservice.composition_order.dto.OrderDto;
import com.microservice.composition_order.feign.OrderFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderFeignClient orderFeignClient;

    public OrderDto save(OrderCreateRequestDto dto){
        return orderFeignClient.create(dto);
    }

    public List<OrderDto> findAll(){
        return orderFeignClient.findAll();
    }
    public OrderDto findById(Long id){
        return orderFeignClient.findById(id);
    }
}
