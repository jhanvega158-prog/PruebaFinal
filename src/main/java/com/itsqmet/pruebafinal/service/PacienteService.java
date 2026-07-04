package com.itsqmet.pruebafinal.service;

import com.itsqmet.pruebafinal.model.Paciente;
import com.itsqmet.pruebafinal.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<Paciente> obtenerTodo() {
        return pacienteRepository.findAll();
    }

    public Optional<Paciente> buscarPorId(Long id) {
        return pacienteRepository.findById(id);
    }

    public Paciente crearPaciente(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public boolean eliminar(Long id) {

        if (pacienteRepository.existsById(id)) {
            pacienteRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public Optional<Paciente> actualizar(Long id, Paciente pacienteActualizado) {

        return pacienteRepository.findById(id).map(paciente -> {

            paciente.setNombre(pacienteActualizado.getNombre());
            paciente.setApellido(pacienteActualizado.getApellido());
            paciente.setCorreo(pacienteActualizado.getCorreo());
            paciente.setTelefono(pacienteActualizado.getTelefono());
            paciente.setEdad(pacienteActualizado.getEdad());
            paciente.setConsultas(pacienteActualizado.getConsultas());

            return pacienteRepository.save(paciente);

        });

    }

    public List<Paciente> buscarPorNombre(String nombre) {
        return pacienteRepository.findByNombreContainingIgnoreCase(nombre);
    }

}