package org.example.dronelog.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class MissaoVoo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMissao;

    private String titulo;
    private String localOperacao;
    private LocalDate dataPrevista;
    private Double areaMapeadaKm2;

    @Enumerated(EnumType.STRING)
    private StatusMissao status;

    @JoinColumn(name = "pilotoId")
    private Piloto piloto;

    @JoinColumn(name = "droneId")
    private Drone drone;

    public MissaoVoo() {}

}
