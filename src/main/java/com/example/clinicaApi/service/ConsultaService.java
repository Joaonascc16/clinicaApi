package com.example.clinicaApi.service;

import com.example.clinicaApi.dtos.ConsultaDto;
import com.example.clinicaApi.entity.ConsultaEntity;
import com.example.clinicaApi.entity.PacienteEntity;
import com.example.clinicaApi.repository.ConsultaRepository;
import com.example.clinicaApi.repository.PacienteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;

    public ConsultaService(ConsultaRepository consultaRepository, PacienteRepository pacienteRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Transactional
    public ConsultaEntity inserirConsulta(ConsultaDto dto) {
        // Busca o paciente pelo email
        PacienteEntity paciente = pacienteRepository.findByEmail(dto.getEmailPaciente())
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado com o email informado."));

        // Validação de conflito de horário
        if (consultaRepository.existsByPacienteIdAndDataConsulta(paciente.getId(), dto.getDataConsulta())) {
            throw new IllegalArgumentException("Já existe uma consulta agendada para este paciente na mesma data/hora.");
        }

        ConsultaEntity consulta = new ConsultaEntity();
        consulta.setTitulo(dto.getTitulo());
        consulta.setDataConsulta(dto.getDataConsulta());
        consulta.setStatus(dto.getStatus() != null ? dto.getStatus() : "AGENDADA");
        consulta.setPaciente(paciente);

        return consultaRepository.save(consulta);
    }

    @Transactional
    public ConsultaEntity atualizarConsulta(Long id, ConsultaDto dto) {
        ConsultaEntity consulta = buscarPorId(id);

        PacienteEntity paciente = pacienteRepository.findByEmail(dto.getEmailPaciente())
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado com o email informado."));

        // Validação de conflito de data (se a data foi alterada)
        if (!consulta.getDataConsulta().equals(dto.getDataConsulta())) {
            if (consultaRepository.existsByPacienteIdAndDataConsulta(paciente.getId(), dto.getDataConsulta())) {
                throw new IllegalArgumentException("Já existe uma consulta agendada para este paciente na mesma data/hora.");
            }
        }

        consulta.setTitulo(dto.getTitulo());
        consulta.setDataConsulta(dto.getDataConsulta());
        consulta.setStatus(dto.getStatus() != null ? dto.getStatus() : consulta.getStatus());
        consulta.setPaciente(paciente);

        return consultaRepository.save(consulta);
    }

    @Transactional
    public void excluirConsulta(Long id) {
        ConsultaEntity consulta = buscarPorId(id);
        consultaRepository.delete(consulta);
    }

    public ConsultaEntity buscarPorId(Long id) {
        return consultaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Consulta não encontrada com ID: " + id));
    }

    public List<ConsultaEntity> listarTodas() {
        return consultaRepository.findAll();
    }
}