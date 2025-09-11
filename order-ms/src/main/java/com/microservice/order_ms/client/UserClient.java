package com.microservice.order_ms.client;

import com.microservice.order_ms.http.UserResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-ms", url = "localhost:8083/api/users")
public interface UserClient {

    @GetMapping("/{id}")
    public UserResponseDto getUserById(@PathVariable Long id);
}
