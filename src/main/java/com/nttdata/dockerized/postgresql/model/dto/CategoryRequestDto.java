package com.nttdata.dockerized.postgresql.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequestDto {

    @NotBlank(message = "El campo no puede estar vacío")
    private String name;
}
