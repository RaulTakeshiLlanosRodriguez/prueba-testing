package com.microservice.user_ms.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSaveResponseDto {

    private Long id;

    private String name;

    private String email;
}
