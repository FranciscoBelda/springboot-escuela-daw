package com.digitechfp.escuela.repository;

import com.digitechfp.escuela.entity.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    List<Profesor> findByNombreCompleto(String nombreCompleto);
}
