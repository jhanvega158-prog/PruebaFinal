package com.itsqmet.pruebafinal.controller;

import com.itsqmet.pruebafinal.model.Medico;
import com.itsqmet.pruebafinal.service.MedicoService;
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
@RequestMapping("/api/medicos")
@CrossOrigin("*")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<Medico>> obtenerTodos() {
        List<Medico> medicos = medicoService.obtenerTodo();
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {

        return medicoService.buscarPorId(id)
                .map(medico -> ResponseEntity.ok((Object) medico))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Médico con id " + id + " no encontrado")));

    }

    @PostMapping
    public ResponseEntity<?> crear(
            @Valid @RequestBody Medico medico,
            BindingResult result) {

        if (result.hasErrors()) {

            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);

        }

        Medico nuevo = medicoService.crearMedico(medico);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "mensaje", "Médico creado correctamente",
                        "medico", nuevo
                ));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        if (medicoService.eliminar(id)) {

            return ResponseEntity.ok(
                    Map.of("mensaje", "Médico eliminado correctamente")
            );

        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "error",
                        "Médico con id " + id + " no encontrado"
                ));

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Medico medico,
            BindingResult result) {

        if (result.hasErrors()) {

            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);

        }

        return medicoService.actualizar(id, medico)

                .map(actualizado -> ResponseEntity.ok(

                        Map.of(
                                "mensaje", "Médico actualizado correctamente",
                                "medico", actualizado
                        )

                ))

                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)

                        .body(Map.of(
                                "error",
                                "Médico con id " + id + " no encontrado"
                        )));

    }

    @GetMapping("/especialidad")
    public ResponseEntity<List<Medico>> buscarPorEspecialidad(
            @RequestParam String especialidad) {

        return ResponseEntity.ok(
                medicoService.buscarPorEspecialidad(especialidad)
        );

    }

}