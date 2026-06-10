package org.example.dronelog.service;

import org.example.dronelog.dto.MissaoVooRequestDTO;
import org.example.dronelog.dto.MissaoVooResponseDTO;
import org.example.dronelog.exception.RecursoNaoEncontradoException;
import org.example.dronelog.model.Drone;
import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.model.StatusMissao;
import org.example.dronelog.repository.MissaoVooRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MissaoVooService {

    @Autowired
    private MissaoVooRepository missaoVooRepository;

    @Autowired
    private PilotoService pilotoService;

    @Autowired
    private DroneService droneService;

    public List<MissaoVooResponseDTO> listar(StatusMissao status, String localOperacao, LocalDate dataPrevista) {
        // TODO: construir a listagem e os filtros necessários.
        return List.of();
    }

    public MissaoVooResponseDTO buscarPorId(Long id) {
        MissaoVoo missaoVoo = buscarMissao(id);
        return toResponse(missaoVoo);
    }

//    public MissaoVooResponseDTO cadastrar(MissaoVooRequestDTO dto) {
//        Drone drone = droneService.buscarPorId(dto.droneId());
//        Piloto piloto = pilotoService.buscarPorId(dto.pilotoId());
//        MissaoVoo missaoVoo = new MissaoVoo();
//
//        missaoVoo.setTitulo(dto.titulo());
//        missaoVoo.setLocalOperacao(dto.localOperacao());
//        missaoVoo.setDataPrevista(dto.dataPrevista());
//        missaoVoo.setAreaMapeadaKm2(dto.areaMapeadaKm2());
//        missaoVoo.setStatus(dto.status());
//        missaoVoo.setPiloto(piloto);
//        missaoVoo.setDrone(drone);
//
//        MissaoVooResponseDTO salvo = toResponse(missaoVooRepository.save(missaoVoo));
//
//        return salvo;
//    }

//    public MissaoVooResponseDTO atualizar(Long id, MissaoVooRequestDTO dto) {
//        Drone drone = droneService.buscarPorId(dto.droneId());
//        Piloto piloto = pilotoService.buscarPorId(dto.pilotoId());
//        MissaoVoo existente = buscarPorId(id);
//
//        existente.setTitulo(dto.titulo());
//        existente.setLocalOperacao(dto.localOperacao());
//        existente.setDataPrevista(dto.dataPrevista());
//        existente.setAreaMapeadaKm2(dto.areaMapeadaKm2());
//        existente.setStatus(dto.status());
//        existente.setPiloto(piloto);
//        existente.setDrone(drone);
//
//        MissaoVooResponseDTO atualizado = toResponse(missaoVooRepository.save(existente));
//
//        return atualizado;
//    }

    public void deletar(Long id) {
        MissaoVoo deletar = buscarMissao(id);
        missaoVooRepository.delete(deletar);
    }

    private MissaoVoo buscarMissao(Long id) {
        return missaoVooRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Missão de voo não encontrada."));
    }

    private MissaoVooResponseDTO toResponse(MissaoVoo missao) {
        return new MissaoVooResponseDTO(
                missao.getIdMissao(),
                missao.getTitulo(),
                missao.getLocalOperacao(),
                missao.getDataPrevista(),
                missao.getAreaMapeadaKm2(),
                missao.getStatus(),
                missao.getPiloto().getIdPiloto(),
                missao.getPiloto().getNome(),
                missao.getDrone().getIdDrone(),
                missao.getDrone().getIdentificador()
        );
    }
}
