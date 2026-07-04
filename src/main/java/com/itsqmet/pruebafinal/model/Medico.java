package com.itsqmet.pruebafinal.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "medicos")
@Data
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacío")
    private String apellido;

    @NotBlank(message = "El correo no puede estar vacío")
    @Email(message = "El correo no tiene un formato válido")
    @Column(unique = true, nullable = false)
    private String correo;

    @NotBlank(message = "El teléfono no puede estar vacío")
    @Pattern(regexp = "\\d{10}", message = "El teléfono debe tener 10 dígitos")
    private String telefono;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 27, message = "El médico debe ser mayor de 27 años")
    private Integer edad;

    @NotBlank(message = "La especialidad es obligatoria")
    private String especialidad;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "perfil_id", nullable = false)
    @JsonIgnoreProperties("medico")
    private Perfil perfil;

    @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("medico")
    private List<Consulta> consultas;

}