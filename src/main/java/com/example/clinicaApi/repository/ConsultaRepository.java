package com.example.clinicaApi.repository;


import com.example.clinicaApi.entity.ConsultaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface ConsultaRepository extends JpaRepository<ConsultaEntity, Long> {
    List<ConsultaEntity> findByPacienteId(Long pacienteId);
    boolean existsByPacienteIdAndDataConsulta(Long pacienteId, LocalDateTime dataConsulta);
}