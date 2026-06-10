//package org.example.dronelog.controller;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.validation.Valid;
//import org.example.dronelog.dto.MissaoVooRequestDTO;
//import org.example.dronelog.dto.MissaoVooResponseDTO;
//import org.example.dronelog.model.StatusMissao;
//import org.example.dronelog.service.MissaoVooService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.format.annotation.DateTimeFormat;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Tag(name = "Missões de voo", description = "Rotas para gerenciamento de missões de voo")
//@RestController
//@RequestMapping("/missoes")
//public class MissaoVooController {
//
//    @Autowired
//    private MissaoVooService missaoVooService;
//
//    @Operation(summary = "Lista todas as missões (permite buscar por status, local de operação e data prevista)")
//    @GetMapping
//    public List<MissaoVooResponseDTO> listar(
//            @RequestParam(required = false) StatusMissao status,
//            @RequestParam(required = false) String localOperacao,
//            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataPrevista
//    ) {
//        return missaoVooService.listar(status, localOperacao, dataPrevista);
//    }
//
//    @Operation(summary = "Busca uma missão por id")
//    @GetMapping("/{id}")
//    public MissaoVooResponseDTO buscarPorId(@PathVariable Long id) {
//        return missaoVooService.buscarPorId(id);
//    }
//
//    @Operation(summary = "Cadastra uma missão")
//    @PostMapping
//    public MissaoVooResponseDTO cadastrar(@RequestBody @Valid MissaoVooRequestDTO dto) {
//        return missaoVooService.cadastrar(dto);
//    }
//
//    @Operation(summary = "Atualiza uma missão")
//    @PutMapping("/{id}")
//    public MissaoVooResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid MissaoVooRequestDTO dto) {
//        return missaoVooService.atualizar(id, dto);
//    }
//
//    @Operation(summary = "Deleta uma missão")
//    @DeleteMapping("/{id}")
//    public void deletar(@PathVariable Long id) {
//        missaoVooService.deletar(id);
//    }
//}
