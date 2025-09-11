package com.microservice.order_ms.client;

import com.microservice.order_ms.http.ProductResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-ms", url = "localhost:8082/api/products")
public interface ProductClient {

    @GetMapping("/{id}")
    public ProductResponseDto findById(@PathVariable Long id);
}
