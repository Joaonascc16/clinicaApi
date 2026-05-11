package com.example.clinicaApi.controller;

import com.example.clinicaApi.dtos.PacienteDto;
import com.example.clinicaApi.entity.PacienteEntity;
import com.example.clinicaApi.service.PacienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    // POST - Inserir Paciente (0.5 ponto)
    @PostMapping
    public ResponseEntity<PacienteEntity> inserirPaciente(@RequestBody PacienteDto dto) {
        PacienteEntity paciente = pacienteService.inserirPaciente(dto);
        return new ResponseEntity<>(paciente, HttpStatus.CREATED);
    }

    // PUT - Atualizar Paciente (0.5 ponto)
    @PutMapping("/{id}")
    public ResponseEntity<PacienteEntity> atualizarPaciente(@PathVariable Long id, @RequestBody PacienteDto dto) {
        PacienteEntity paciente = pacienteService.atualizarPaciente(id, dto);
        return ResponseEntity.ok(paciente);
    }

    // DELETE - Excluir Paciente (0.5 ponto)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirPaciente(@PathVariable Long id) {
        pacienteService.excluirPaciente(id);
        return ResponseEntity.noContent().build();
    }

    // GET - Consultar Paciente (0.5 ponto)
    @GetMapping("/{id}")
    public ResponseEntity<PacienteEntity> consultarPaciente(@PathVariable Long id) {
        PacienteEntity paciente = pacienteService.buscarPorId(id);
        return ResponseEntity.ok(paciente);
    }

    // GET - Listar todos os pacientes
    @GetMapping
    public ResponseEntity<List<PacienteEntity>> listarTodos() {
        List<PacienteEntity> pacientes = pacienteService.listarTodos();
        return ResponseEntity.ok(pacientes);
    }
}