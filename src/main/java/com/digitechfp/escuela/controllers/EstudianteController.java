package com.digitechfp.escuela.controllers;

import com.digitechfp.escuela.entity.Estudiante;
import com.digitechfp.escuela.entity.PerfilAcademico;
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
    public ResponseEntity<List<Estudiante>> findAll(){
        return ResponseEntity.ok(estudianteService.findAll());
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

                    // Relación 1a1
                    if (datosEstudiante.getPerfilAcademico() != null){
                        if (estudianteExistente.getPerfilAcademico() != null){
                            // TENGO PERFIL ACADÉMICO, POR LO TANTO LO MODIFICO
                            estudianteExistente.getPerfilAcademico().setBiografia(datosEstudiante.getPerfilAcademico().getBiografia());
                            estudianteExistente.getPerfilAcademico().setNivelIngles(datosEstudiante.getPerfilAcademico().getNivelIngles());
                        }else {
                            // NO TENGO PERFIL ACADEMICO, LE CREO UNO NUEVO
                            estudianteExistente.setPerfilAcademico(datosEstudiante.getPerfilAcademico());
                        }
                    }else {
                        // SI ENVIAMOS NULL, SE DESVINCULA O ELIMINA LA RELACIÓN
                        estudianteExistente.setPerfilAcademico(null);
                    }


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
                            case "perfilAcademico":
                                if (valor instanceof Map){
                                    @SuppressWarnings("unchecked") Map<String, Object> datosExpediente = (Map<String, Object>) valor;

                                    // SI EL ESTUDIANTE NO TIENE EXPEDIENTE PREVIO, CREAMOS UNO
                                    PerfilAcademico perfilAcademico = estudianteExistente.getPerfilAcademico();
                                    if (perfilAcademico == null){
                                        perfilAcademico = new PerfilAcademico();
                                    }
                                    estudianteExistente.setPerfilAcademico(perfilAcademico);

                                    // ACTUALIZAMOS LOS CAMPOS INCLUIDOS EN EL JSON
                                    if (datosExpediente.containsKey("biografia")){
                                        perfilAcademico.setBiografia((String) datosExpediente.get("biografia"));
                                    }
                                    if (datosExpediente.containsKey("nivelIngles")){
                                        perfilAcademico.setNivelIngles((String) datosExpediente.get("nivelIngles"));
                                    }

                                } else if (valor == null) {
                                    estudianteExistente.setPerfilAcademico(null);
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
