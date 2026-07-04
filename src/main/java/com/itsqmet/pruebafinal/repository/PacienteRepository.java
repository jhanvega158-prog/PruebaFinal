package com.itsqmet.pruebafinal.repository;

import com.itsqmet.pruebafinal.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    List<Paciente> findByNombreContainingIgnoreCase(String nombre);

}