package com.example.clinicaApi.controller;

import com.example.clinicaApi.dtos.ConsultaDto;
import com.example.clinicaApi.entity.ConsultaEntity;
import com.example.clinicaApi.service.ConsultaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    // POST - Inserir Consulta (1.0 ponto)
    @PostMapping
    public ResponseEntity<ConsultaEntity> inserirConsulta(@RequestBody ConsultaDto dto) {
        ConsultaEntity consulta = consultaService.inserirConsulta(dto);
        return new ResponseEntity<>(consulta, HttpStatus.CREATED);
    }

    // PUT - Atualizar Consulta (1.0 ponto)
    @PutMapping("/{id}")
    public ResponseEntity<ConsultaEntity> atualizarConsulta(@PathVariable Long id, @RequestBody ConsultaDto dto) {
        ConsultaEntity consulta = consultaService.atualizarConsulta(id, dto);
        return ResponseEntity.ok(consulta);
    }

    // DELETE - Excluir Consulta (1.0 ponto)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirConsulta(@PathVariable Long id) {
        consultaService.excluirConsulta(id);
        return ResponseEntity.noContent().build();
    }

    // GET - Consultar Consulta (1.0 ponto)
    @GetMapping("/{id}")
    public ResponseEntity<ConsultaEntity> consultarConsulta(@PathVariable Long id) {
        ConsultaEntity consulta = consultaService.buscarPorId(id);
        return ResponseEntity.ok(consulta);
    }

    // GET - Listar todas as consultas
    @GetMapping
    public ResponseEntity<List<ConsultaEntity>> listarTodas() {
        List<ConsultaEntity> consultas = consultaService.listarTodas();
        return ResponseEntity.ok(consultas);
    }
}