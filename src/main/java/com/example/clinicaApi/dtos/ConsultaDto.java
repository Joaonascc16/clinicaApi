package com.example.clinicaApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class ConsultaDto {

    private Long id; // usado apenas em atualização

    @NotBlank(message = "Título é obrigatório")
    private String titulo;

    @NotNull(message = "Data da consulta é obrigatória")
    private LocalDateTime dataConsulta;

    private String status;

    @NotBlank(message = "Email do paciente é obrigatório")
    private String emailPaciente;

    // Construtores
    public ConsultaDto() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public LocalDateTime getDataConsulta() { return dataConsulta; }
    public void setDataConsulta(LocalDateTime dataConsulta) { this.dataConsulta = dataConsulta; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getEmailPaciente() { return emailPaciente; }
    public void setEmailPaciente(String emailPaciente) { this.emailPaciente = emailPaciente; }
}