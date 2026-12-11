package com.digitechfp.escuela.controllers;

import com.digitechfp.escuela.entity.Profesor;
import com.digitechfp.escuela.services.ProfesorService;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/profesores")
public class ProfesorController {
    private final ProfesorService profesorService;

    public ProfesorController(ProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    @GetMapping
    public List<Profesor> findAll(){
        return profesorService.findAll();
    }

    @GetMapping("/findOne/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id){
        return profesorService.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap("mensaje","Profesor no encontrado")));
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Profesor profesor){
        Profesor nuevoProfesor = profesorService.save(profesor);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProfesor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> fullUpdate(@PathVariable Long id, @RequestBody Profesor profesor){
        return profesorService.findById(id)
                .<ResponseEntity<?>>map(profesorExistente -> {
                    profesorExistente.setNombreCompleto(profesor.getNombreCompleto());
                    profesorExistente.setEspecialidad(profesor.getEspecialidad());
                    profesorExistente.setExperienciaAnios(profesor.getExperienciaAnios());

                    Profesor profesorActualizado = profesorService.save(profesorExistente);
                    return ResponseEntity.ok(profesorActualizado);
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap("mensaje","Profesor no encontrado")));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<?> partialUpdate(@PathVariable Long id, @RequestBody Map<String, Object> campos){
        return profesorService.findById(id)
                .<ResponseEntity<?>>map(profesorExistente -> {
                    campos.forEach((campo, valor) -> {
                                switch (campo) {
                                    case "nombreCompleto":
                                        profesorExistente.setNombreCompleto((String) valor);
                                        break;
                                    case "especialidad":
                                        profesorExistente.setEspecialidad((String) valor);
                                        break;
                                    case "experienciaAnios":
                                        if (valor instanceof Number) {
                                            profesorExistente.setExperienciaAnios(((Number) valor).intValue());
                                        }
                                        break;
                                }
                            }
                    );
                    Profesor profesorActualizado = profesorService.save(profesorExistente);
                    return ResponseEntity.ok(profesorActualizado);
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap("mensaje","Profesor no encontrado")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id){
        if (profesorService.existsById(id)){
            profesorService.deleteById(id);
            return ResponseEntity.ok(Collections.singletonMap("mensaje","Profesor borrado."));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Collections.singletonMap("mensaje","Profesor no encontrado"));
    }

}
