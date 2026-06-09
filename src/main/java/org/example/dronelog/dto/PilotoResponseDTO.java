package org.example.dronelog.dto;

public record PilotoResponseDTO(
        Long IdPiloto,
        String nome,
        Integer registroAnac,
        String email,
        Boolean ativo
) {}
