package com.hugo.rrhh_backend.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record EmpleadoRequestDTO (

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min=2,max=100,message = "El nombre debe tener 2 y 100 caracteres")
    String nombre,

    @NotBlank
    @Email(message = "Formato de email inválido(ejemplo@empresa.com)")
    String email,

    @NotBlank(message = "El puesto es obligatorio")
    String puesto,

    @NotNull(message = "El salario no puede ser nulo")
    @DecimalMin(value = "1130.00",inclusive = true, message = "El salario no puede ser menor al vital")
    BigDecimal salario
){

}
