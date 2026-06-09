package org.example.dronelog.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PilotoRequestDTO(
        //TODO: colocar atributos que serão requisitados para registro.
        @NotBlank(message = "Insira o nome do piloto")
        String nome,

        @NotNull(message = "Insira o registro Anac do piloto")
        @Positive(message = "Registro inserido é inválido")
        Integer registroAnac,

        @NotBlank(message = "Inisira o email do piloto (com @)")
        @Email(message = "Email inválido")
        String email,

        @NotNull(message = "Insira se o piloto está disponível")
        @Positive(message = "Disponibilidade inválida")
        Boolean ativo

) {}
