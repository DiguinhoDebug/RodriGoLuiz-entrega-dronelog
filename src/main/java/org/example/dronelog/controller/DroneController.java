package org.example.dronelog.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.dronelog.dto.DroneRequestDTO;
import org.example.dronelog.dto.DroneResponseDTO;
import org.example.dronelog.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Drones", description = "Rotas para gerenciamento de drones")
@RestController
@RequestMapping("/drones")
public class DroneController {

    @Autowired
    private DroneService droneService;

    @Operation(summary = "Lista todos os drones (permite buscar por disponibilidade)")
    @GetMapping("/listar/{disponivel}")
    public List<DroneResponseDTO> listar(@RequestParam(required = false) Boolean disponivel) {
        return droneService.listar(disponivel);
    }

    @Operation(summary = "Buscar um drone por id")
    @GetMapping("/{id}")
    public DroneResponseDTO buscarPorId(@PathVariable Long id) {
        return droneService.buscarPorId(id);
    }

    @Operation(summary = "Cadastrar drone")
    @PostMapping
    public DroneResponseDTO cadastrar(@RequestBody @Valid DroneRequestDTO dto) {
        return droneService.cadastrar(dto);
    }

    @Operation(summary = "Atualizar o cadastro de um drone")
    @PutMapping("/{id}")
    public DroneResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid DroneRequestDTO dto) {
        // TODO: conferir se a atualização segue o mesmo padrão do cadastro.
        return droneService.atualizar(id, dto);
    }

    @Operation(summary = "Deletar drones que não possuam missões cadastradas")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        // TODO: verificar se existe alguma regra antes de remover.
        droneService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
