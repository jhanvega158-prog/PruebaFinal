package com.itsqmet.pruebafinal.service;

import com.itsqmet.pruebafinal.model.Consulta;
import com.itsqmet.pruebafinal.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;

    public List<Consulta> obtenerTodo() {
        return consultaRepository.findAll();
    }

    public Optional<Consulta> buscarPorId(Long id) {
        return consultaRepository.findById(id);
    }

    public Consulta crearConsulta(Consulta consulta) {
        return consultaRepository.save(consulta);
    }

    public boolean eliminar(Long id) {

        if (consultaRepository.existsById(id)) {
            consultaRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public Optional<Consulta> actualizar(Long id, Consulta consultaActualizada) {

        return consultaRepository.findById(id).map(consulta -> {

            consulta.setFecha(consultaActualizada.getFecha());
            consulta.setDiagnostico(consultaActualizada.getDiagnostico());
            consulta.setTratamiento(consultaActualizada.getTratamiento());
            consulta.setObservaciones(consultaActualizada.getObservaciones());
            consulta.setMedico(consultaActualizada.getMedico());
            consulta.setPaciente(consultaActualizada.getPaciente());

            return consultaRepository.save(consulta);

        });

    }

}