package com.shipka.cowork_flow.space.dto;

import java.math.BigDecimal;
import java.util.Set;

import com.shipka.cowork_flow.space.domain.SpaceType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CreateSpaceRequest (

        @NotBlank(message = "El nombre del espacio es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String name,

        String description,

        @NotNull(message = "El tipo de espacio es obligatorio")
        SpaceType type,

        @NotNull(message = "La capacidad es obligatoria")
        @Positive(message = "La capacidad debe ser mayor a cero")
        Integer capacity,

        @NotNull(message = "La tarifa por hora es obligatoria")
        @PositiveOrZero(message = "La tarifa por hora no puede ser negativa")
        BigDecimal hourlyRate,

        Set<String> amenities

){




    

}
