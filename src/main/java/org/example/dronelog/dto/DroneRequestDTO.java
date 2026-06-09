package org.example.dronelog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DroneRequestDTO(
        @NotBlank(message = "Preencha o identificador do drone")
        String identificador,

        @NotBlank(message = "Preencha o modelo do drone")
        String modelo,

        @NotNull(message = "Preencha a autonomia do drone (minutos)")
        @Positive(message = "Insira uma autonomia maior que zero")
        Integer autonomiaMinutos,

        @NotNull(message = "Insira a disponibilidade do drone")
        @Positive(message = "Disponibilidade inválida")
        Boolean disponivel
) {}
