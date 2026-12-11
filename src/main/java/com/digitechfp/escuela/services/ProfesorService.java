package com.digitechfp.escuela.services;

import com.digitechfp.escuela.entity.Profesor;
import com.digitechfp.escuela.repository.ProfesorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService {
    private final ProfesorRepository profesorRepository;

    public ProfesorService(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    public List<Profesor> findAll(){
        return profesorRepository.findAll();
    }

    public Optional<Profesor> findById(Long id){
        return profesorRepository.findById(id);
    }

    public Profesor save(Profesor profesor){
        return profesorRepository.save(profesor);
    }

    public void deleteById(Long id){
        profesorRepository.deleteById(id);
    }

    public boolean existsById(Long id){
        return profesorRepository.existsById(id);
    }

    public List<Profesor> findByNombreCompleto(String nombreCompleto){
        return profesorRepository.findByNombreCompleto(nombreCompleto);
    }
}
