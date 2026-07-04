package com.itsqmet.pruebafinal.controller;

import com.itsqmet.pruebafinal.model.Usuario;
import com.itsqmet.pruebafinal.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin("*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> obtenerTodos() {
        List<Usuario> usuarios = usuarioService.obtenerTodos();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return usuarioService.obtenerPorId(id)

                .map(usuario -> ResponseEntity.ok((Object) usuario))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)

                        .body(Map.of(
                                "error",
                                "Usuario con id " + id + " no encontrado"
                        )));
    }

    @PostMapping
    public ResponseEntity<?> crear(
            @Valid @RequestBody Usuario usuario,
            BindingResult result) {
        if (result.hasErrors()) {

            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);

        }

        Optional<String> error = usuarioService.registrar(usuario);

        if (error.isPresent()) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)

                    .body(Map.of(
                            "error",
                            error.get()
                    ));

        }

        return ResponseEntity.status(HttpStatus.CREATED)

                .body(Map.of(
                        "mensaje",
                        "Usuario creado correctamente"
                ));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        if (usuarioService.eliminar(id)) {

            return ResponseEntity.ok(

                    Map.of(
                            "mensaje",
                            "Usuario eliminado correctamente"
                    )

            );

        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)

                .body(Map.of(
                        "error",
                        "Usuario con id " + id + " no encontrado"
                ));

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Usuario usuario,
            BindingResult result) {

        if (result.hasErrors()) {

            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);

        }

        return usuarioService.actualizar(id, usuario)

                .map(actualizado -> ResponseEntity.ok(

                        Map.of(
                                "mensaje",
                                "Usuario actualizado correctamente",
                                "usuario",
                                actualizado
                        )

                ))

                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)

                        .body(Map.of(
                                "error",
                                "Usuario con id " + id + " no encontrado"
                        )));

    }

    @GetMapping("/usuario")
    public ResponseEntity<?> buscarPorUsuario(
            @RequestParam String usuario) {

        return usuarioService.buscarPorUsuario(usuario)

                .map(encontrado -> ResponseEntity.ok((Object) encontrado))

                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)

                        .body(Map.of(
                                "error",
                                "Usuario " + usuario + " no encontrado"
                        )));

    }

    @GetMapping("/rol")
    public ResponseEntity<List<Usuario>> buscarPorRol(
            @RequestParam String rol) {

        return ResponseEntity.ok(
                usuarioService.buscarPorRol(rol)

        );

    }

}