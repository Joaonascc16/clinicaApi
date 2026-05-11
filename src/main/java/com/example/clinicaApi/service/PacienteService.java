package com.example.clinicaApi.service;

import com.example.clinicaApi.dtos.PacienteDto;
import com.example.clinicaApi.entity.PacienteEntity;
import com.example.clinicaApi.repository.PacienteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    @Transactional
    public PacienteEntity inserirPaciente(PacienteDto dto) {
        // Verifica se já existe paciente com o mesmo email
        if (pacienteRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Já existe um paciente cadastrado com este email.");
        }

        PacienteEntity paciente = new PacienteEntity();
        paciente.setNome(dto.getNome());
        paciente.setEmail(dto.getEmail());

        return pacienteRepository.save(paciente);
    }

    @Transactional
    public PacienteEntity atualizarPaciente(Long id, PacienteDto dto) {
        PacienteEntity paciente = buscarPorId(id);

        // Verifica se o novo email já pertence a outro paciente
        pacienteRepository.findByEmail(dto.getEmail())
                .ifPresent(p -> {
                    if (!p.getId().equals(id)) {
                        throw new IllegalArgumentException("Email já cadastrado por outro paciente.");
                    }
                });

        paciente.setNome(dto.getNome());
        paciente.setEmail(dto.getEmail());

        return pacienteRepository.save(paciente);
    }

    @Transactional
    public void excluirPaciente(Long id) {
        PacienteEntity paciente = buscarPorId(id);
        pacienteRepository.delete(paciente);
    }

    public PacienteEntity buscarPorId(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado com ID: " + id));
    }

    public List<PacienteEntity> listarTodos() {
        return pacienteRepository.findAll();
    }
}