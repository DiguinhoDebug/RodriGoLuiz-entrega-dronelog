package org.example.dronelog.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.example.dronelog.dto.DroneRequestDTO;
import org.example.dronelog.dto.DroneResponseDTO;
import org.example.dronelog.dto.PilotoRequestDTO;
import org.example.dronelog.dto.PilotoResponseDTO;
import org.example.dronelog.service.PilotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pilotos")
public class PilotoController {

    @Autowired
    private PilotoService pilotoService;

    @Operation(summary = "Lista todos os pilotos (permite buscar por nome)")
    @GetMapping("/listar/{nome}")
    public List<PilotoResponseDTO> listar(@RequestParam(required = false) String nome) {
        // TODO: adaptar a listagem para aceitar uma consulta simples.
        return pilotoService.listar(nome);
    }

    @Operation(summary = "Buscar piloto por id")
    @GetMapping("/buscar/{id}")
    public PilotoResponseDTO buscarPorId(@PathVariable Long id) {
        return pilotoService.buscarPorId(id);
    }

    @Operation(summary = "Cadastrar piloto")
    @PostMapping
    public PilotoResponseDTO cadastrar(@RequestBody @Valid PilotoRequestDTO dto) {
        return pilotoService.cadastrar(dto);
    }


    @Operation(summary = "Atualizar cadastro de um piloto")
    @PutMapping("/{id}")
    public PilotoResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid PilotoRequestDTO dto) {
        // TODO: finalizar o fluxo de atualização.
        return pilotoService.atualizar(id, dto);
    }

    @Operation(summary = "Deletar um piloto que não tenha nenhuma missão cadastrada")
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        // TODO: encaminhar a remoção para a camada adequada.
        pilotoService.deletar(id);
    }
}
