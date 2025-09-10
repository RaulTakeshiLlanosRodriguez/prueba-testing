package com.nttdata.dockerized.postgresql.model.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdateRequestDto {

    @NotBlank(message = "El campo no puede estar vacío")
    private String name;

    @NotBlank(message = "El campo no puede estar vacío")
    @Email(message = "Ingrese un formato de email válido")
    private String email;

    @NotBlank(message = "El campo no puede estar vacío")
    private Boolean active;
}
