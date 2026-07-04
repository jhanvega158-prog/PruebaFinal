package com.itsqmet.pruebafinal.repository;

import com.itsqmet.pruebafinal.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    List<Medico> findByPerfilEspecialidadIgnoreCase(String especialidad);

}