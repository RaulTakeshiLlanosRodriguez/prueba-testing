package com.microservice.order_ms.http;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class UserResponseDto {
    private Long id;

    private String name;

    private String email;

    private LocalDateTime fechaRegistro;

    private String status;
}
