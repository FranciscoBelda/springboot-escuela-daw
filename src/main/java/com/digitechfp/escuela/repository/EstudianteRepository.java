package com.digitechfp.escuela.repository;

import com.digitechfp.escuela.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    List<Estudiante> findByNombre(String nombre);
    boolean existsByNombre(String nombre);
    boolean existsByEmail(String email);
}
