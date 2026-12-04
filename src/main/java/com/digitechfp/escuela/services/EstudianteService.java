package com.digitechfp.escuela.services;

import com.digitechfp.escuela.entity.Estudiante;
import com.digitechfp.escuela.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<Estudiante> findAll(){
        return estudianteRepository.findAll();
    }

    public Optional<Estudiante> findById(Long id){
        return estudianteRepository.findById(id);
    }

    public void deleteById(Long id) {
        estudianteRepository.deleteById(id);
    }

    public Estudiante save(Estudiante estudiante){
        return estudianteRepository.save(estudiante);
    }

    public List<Estudiante> findByNombre(String nombre){
        return estudianteRepository.findByNombre(nombre);
    }

    public boolean existsByEmail(String email){
        return estudianteRepository.existsByEmail(email);
    }
    public boolean existsById(Long id){
        return estudianteRepository.existsById(id);
    }
}
