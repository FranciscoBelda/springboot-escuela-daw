package com.digitechfp.escuela.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "estudiante")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "edad")
    private int edad;

    // ESTUDIANTE ES PARTE DOMINANTE EN RELACIÓN 1a1
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "perfil_id", referencedColumnName = "id")
    private PerfilAcademico perfilAcademico;

    // CONSTRUCTOR SIN ID PARA INSERTAR NUEVOS ESTUDIANTES


    public Estudiante(String nombre, String email, int edad, PerfilAcademico perfilAcademico) {
        this.nombre = nombre;
        this.email = email;
        this.edad = edad;
        this.perfilAcademico = perfilAcademico;
    }
}
