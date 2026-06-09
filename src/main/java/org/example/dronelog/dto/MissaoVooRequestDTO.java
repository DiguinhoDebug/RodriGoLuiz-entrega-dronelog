package org.example.dronelog.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.example.dronelog.model.Drone;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.model.StatusMissao;

import java.time.LocalDate;

public record MissaoVooRequestDTO(
        //TODO: pedir atributos para criar registro.
    @NotBlank(message = "Insira o título da missão")
    String titulo,

    @NotBlank(message = "Insira o local da operação")
    String localOperacao,

    @FutureOrPresent(message = "Insira uma data prevista válida")
    @NotNull(message = "Insira uma data prevista")
    LocalDate dataPrevista,

    @NotNull(message = "Insira o total da área mapeada (KM2)")
    @Positive(message = "O valor da área mapeada é inválido (menor que 0)")
    Double areaMapeadaKm2,

    @NotEmpty(message = "Insira o status da missão")
    StatusMissao status,

    @NotNull(message = "Insira o piloto responsável")
    @Positive(message = "O id do piloto é inválido")
    Long pilotoId,

    @NotNull(message = "Insira qual drone está sendo/será utilizado na missão")
    @Positive(message = "O id do drone é inválido")
    Long droneId
) {
}
