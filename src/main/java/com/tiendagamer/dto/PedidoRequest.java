package com.tiendagamer.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public record PedidoRequest(
        @NotNull(message = "Debes enviar los datos del cliente")
        @Valid
        Cliente cliente,

        @NotEmpty(message = "Debes enviar al menos un producto")
        List<@Valid Item> productos) {

    @Schema(name = "PedidoClienteRequest")
    public record Cliente(
            @NotBlank(message = "El nombre es obligatorio") String nombre,
            @NotBlank(message = "El correo es obligatorio")
            @Email(message = "Correo electrónico no válido") String correo,
            @NotBlank(message = "El teléfono es obligatorio") String telefono,
            @NotBlank(message = "La dirección es obligatoria") String direccion,
            @NotBlank(message = "La región es obligatoria") String region,
            @NotBlank(message = "La comuna es obligatoria") String comuna) {
    }

    @Schema(name = "PedidoItemRequest")
    public record Item(
            @NotNull(message = "El producto es obligatorio") Long id,
            @NotNull(message = "La cantidad es obligatoria")
            @Positive(message = "La cantidad debe ser mayor a cero") Integer cantidad) {
    }
}