package com.microservice.composition_order.feign;

import com.microservice.composition_order.dto.OrderCreateRequestDto;
import com.microservice.composition_order.dto.OrderDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "order-ms", url = "localhost:8081/api/orders")
public interface OrderFeignClient {

    @PostMapping
    OrderDto create(@RequestBody OrderCreateRequestDto requestDto);

    @GetMapping
    List<OrderDto> findAll();
}
