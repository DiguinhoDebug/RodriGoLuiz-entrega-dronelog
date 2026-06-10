package org.example.dronelog.service;

import org.example.dronelog.dto.PilotoRequestDTO;
import org.example.dronelog.dto.PilotoResponseDTO;
import org.example.dronelog.exception.RecursoNaoEncontradoException;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.repository.PilotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PilotoService {

    @Autowired
    private PilotoRepository pilotoRepository;

    public List<PilotoResponseDTO> listar(String nome) {
        List<PilotoResponseDTO> resposta = new ArrayList<>();
        if (!nome.isEmpty()) {
            resposta = pilotoRepository.findByNomeContainingIgnoreCase(nome).stream().map(this::toResponse).toList();
        }
        if (nome.isEmpty()) {
            resposta =  pilotoRepository.findAll().stream().map(this::toResponse).toList();
        }
        return resposta;
    }

    public PilotoResponseDTO buscarPorId(Long id) {
        Piloto piloto = buscarPiloto(id);
        return toResponse(piloto);
    }

    public PilotoResponseDTO cadastrar(PilotoRequestDTO dto) {
        Piloto piloto = new Piloto();

        return toResponse(pilotoRepository.save(piloto));
    }

    public PilotoResponseDTO atualizar(Long id, PilotoRequestDTO dto) {
        Piloto existente = buscarPiloto(id);

        existente.setNome(dto.nome());
        existente.setRegistroAnac(dto.registroAnac());
        existente.setEmail(dto.email());
        existente.setAtivo(dto.ativo());

        PilotoResponseDTO salvo = toResponse(pilotoRepository.save(existente));

        return salvo;
    }

    public void deletar(Long id) {
        Piloto piloto = buscarPiloto(id);

        if (!piloto.getMissoes().isEmpty()) {
            return;
        }

        if (piloto.getMissoes().isEmpty()) {
            pilotoRepository.delete(piloto);
        }
    }

    private Piloto buscarPiloto(Long id) {
        return pilotoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Piloto não encontrado"));
    }

    private PilotoResponseDTO toResponse(Piloto piloto) {
        return new PilotoResponseDTO(
                piloto.getIdPiloto(),
                piloto.getNome(),
                piloto.getRegistroAnac(),
                piloto.getEmail(),
                piloto.getAtivo()
        );
    }
}
