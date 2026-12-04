package com.digitechfp.escuela.controllers;

import com.digitechfp.escuela.entity.Estudiante;
import com.digitechfp.escuela.services.EstudianteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/estudiantes")
public class EstudianteController {
    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createEstudiante(@RequestBody Estudiante estudiante){
        if (estudianteService.existsByEmail(estudiante.getEmail())){
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Collections.singletonMap("message","The email was already registered."));
        }
        Estudiante nuevoEstudiante = estudianteService.save(estudiante);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEstudiante);
    }

    @GetMapping("/all")
    public List<Estudiante> findAll(){
        return estudianteService.findAll();
    }

    @GetMapping("/estudiante/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        return estudianteService.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap("message","Estudiante NOT found")));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> fullUpdate(@PathVariable Long id, @RequestBody Estudiante datosEstudiante){
        return estudianteService.findById(id)
                .<ResponseEntity<?>>map(estudianteExistente -> {
                    estudianteExistente.setNombre(datosEstudiante.getNombre());
                    estudianteExistente.setEmail(datosEstudiante.getEmail());
                    estudianteExistente.setEdad(datosEstudiante.getEdad());

                    Estudiante estudianteActualizado = estudianteService.save(estudianteExistente);
                    return ResponseEntity.status(HttpStatus.OK)
                            .body(Collections.singletonMap("message","Estudiante updated, successfully"));
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap("message","Estudiante NOT found")));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<?> partialUpdate(@PathVariable Long id, @RequestBody Map<String, Object> campos){
        return estudianteService.findById(id)
                .<ResponseEntity<?>>map(estudianteExistente -> {
                    campos.forEach((campo, valor) -> {
                        switch (campo) {
                            case "nombre":
                                estudianteExistente.setNombre((String) valor);
                                break;
                            case "email":
                                estudianteExistente.setEmail((String) valor);
                                break;
                            case "edad":
                                if (valor instanceof Number) {
                                    estudianteExistente.setEdad(((Number) valor).intValue());
                                }
                                break;
                        }
                    });
                    Estudiante estudianteActualizado = estudianteService.save(estudianteExistente);
                    return ResponseEntity.status(HttpStatus.OK)
                            .body(Collections.singletonMap("message","Estudiante updated, successfully"));
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap("message","Estudiante NOT found")));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEstudiante(@PathVariable Long id){
        if (estudianteService.existsById(id)){
            estudianteService.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body(Collections.singletonMap("message","Estudiante deleted successfully"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Collections.singletonMap("message","Estudiante NOT found"));

    }
}
