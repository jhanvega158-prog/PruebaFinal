package com.itsqmet.pruebafinal.controller;

import com.itsqmet.pruebafinal.model.Paciente;
import com.itsqmet.pruebafinal.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin("*")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public ResponseEntity<List<Paciente>> obtenerTodos() {

        List<Paciente> pacientes = pacienteService.obtenerTodo();

        return ResponseEntity.ok(pacientes);

    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {

        return pacienteService.buscarPorId(id)
                .map(paciente -> ResponseEntity.ok((Object) paciente))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                                "error",
                                "Paciente con id " + id + " no encontrado"
                        )));

    }

    @PostMapping
    public ResponseEntity<?> crear(
            @Valid @RequestBody Paciente paciente,
            BindingResult result) {

        if (result.hasErrors()) {

            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);

        }

        Paciente nuevo = pacienteService.crearPaciente(paciente);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "mensaje", "Paciente creado correctamente",
                        "paciente", nuevo
                ));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        if (pacienteService.eliminar(id)) {

            return ResponseEntity.ok(
                    Map.of(
                            "mensaje",
                            "Paciente eliminado correctamente"
                    )
            );

        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "error",
                        "Paciente con id " + id + " no encontrado"
                ));

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Paciente paciente,
            BindingResult result) {

        if (result.hasErrors()) {

            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);

        }

        return pacienteService.actualizar(id, paciente)
                .map(actualizado -> ResponseEntity.ok(
                        Map.of(
                                "mensaje", "Paciente actualizado correctamente",
                                "paciente", actualizado
                        )
                ))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                                "error",
                                "Paciente con id " + id + " no encontrado"
                        )));

    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Paciente>> buscarPorNombre(
            @RequestParam String nombre) {

        return ResponseEntity.ok(
                pacienteService.buscarPorNombre(nombre)
        );

    }

}