package com.example.clinicaApi.repository;

import com.example.clinicaApi.entity.ConsultaEntity;
import com.example.clinicaApi.entity.PacienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<PacienteEntity, Long> {
}
