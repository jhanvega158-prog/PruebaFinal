package com.itsqmet.pruebafinal.controller;

import com.itsqmet.pruebafinal.model.Consulta;
import com.itsqmet.pruebafinal.service.ConsultaService;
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
@RequestMapping("/api/consultas")
@CrossOrigin("*")
public class ConsultaController {

    @Autowired
    private ConsultaService consultaService;

    @GetMapping
    public ResponseEntity<List<Consulta>> obtenerTodos() {

        List<Consulta> consultas = consultaService.obtenerTodo();

        return ResponseEntity.ok(consultas);

    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {

        return consultaService.buscarPorId(id)
                .map(consulta -> ResponseEntity.ok((Object) consulta))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                                "error",
                                "Consulta con id " + id + " no encontrada"
                        )));

    }

    @PostMapping
    public ResponseEntity<?> crear(
            @Valid @RequestBody Consulta consulta,
            BindingResult result) {

        if (result.hasErrors()) {

            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);

        }

        Consulta nueva = consultaService.crearConsulta(consulta);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "mensaje", "Consulta creada correctamente",
                        "consulta", nueva
                ));

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Consulta consulta,
            BindingResult result) {

        if (result.hasErrors()) {

            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);

        }

        return consultaService.actualizar(id, consulta)
                .map(actualizado -> ResponseEntity.ok(
                        Map.of(
                                "mensaje", "Consulta actualizada correctamente",
                                "consulta", actualizado
                        )
                ))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                                "error",
                                "Consulta con id " + id + " no encontrada"
                        )));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        if (consultaService.eliminar(id)) {

            return ResponseEntity.ok(
                    Map.of(
                            "mensaje",
                            "Consulta eliminada correctamente"
                    )
            );

        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "error",
                        "Consulta con id " + id + " no encontrada"
                ));

    }

}