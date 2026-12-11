package com.digitechfp.escuela.config;

import com.digitechfp.escuela.entity.Estudiante;
import com.digitechfp.escuela.entity.PerfilAcademico;
import com.digitechfp.escuela.entity.Profesor;
import com.digitechfp.escuela.repository.EstudianteRepository;
import com.digitechfp.escuela.repository.ProfesorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.Optional;

@Configuration
public class InializadorDatos {

    @Bean
    CommandLineRunner initData(EstudianteRepository estudianteRepository, ProfesorRepository profesorRepository){
        return args -> {
            // Vamos a crear un estudiante y lo vamos a guardar
            PerfilAcademico perfilAcademico1 = new PerfilAcademico("Estudiante PRO","C1");
            PerfilAcademico perfilAcademico2 = new PerfilAcademico("Estudiante GAÑÁN","A1");

            Estudiante estudiante1 = new Estudiante("Paco","paco@perfumerias.com",32, perfilAcademico1);
            Estudiante estudiante2 = new Estudiante("Laura","laura@losmisterios.com",32, perfilAcademico2);
            estudianteRepository.save(estudiante1);
            estudianteRepository.save(estudiante2);
            System.out.println("Estudiantes guardados correctamente en la base de datos.");

            // Buscamos todos y por ID
            // TODOS
            System.out.println("Listado completo de los estudiantes: ");
            for (Estudiante e: estudianteRepository.findAll()){
                System.out.println("- ID: "+e.getId()+ " - "+ e.getNombre()+ " ("+ e.getEmail()+") - "+ e.getEdad()+" años.");
            }

            // POR ID
            System.out.println("Estudiante número 2:");
            Optional<Estudiante> estudiante = estudianteRepository.findById(2L);
            estudiante.ifPresent(e ->
                    System.out.println("- ID: "+e.getId()+ " - "+ e.getNombre()+ " ("+ e.getEmail()+") - "+ e.getEdad()+" años."));


            // ACTUALIZAR
            System.out.println("Actualizamos el estudiante número 2:");
            Estudiante estudianteEncontrado = estudianteRepository.findById(2L).orElseThrow();
            estudianteEncontrado.setNombre("Sara");
            estudianteEncontrado.setEmail("sara@digitechfp.com");
            estudianteEncontrado.setEdad(22);

            estudianteRepository.save(estudianteEncontrado);

            for (Estudiante e: estudianteRepository.findByNombre("Sara")){
                System.out.println("- ID: "+e.getId()+ " - "+ e.getNombre()+ " ("+ e.getEmail()+") - "+ e.getEdad()+" años.");
            }

            // BORRAR
            System.out.println("Borramos el estudiante número 1");
            estudianteRepository.deleteById(1L);

            System.out.println("Listado completo de los estudiantes: ");
            for (Estudiante e: estudianteRepository.findAll()){
                System.out.println("- ID: "+e.getId()+ " - "+ e.getNombre()+ " ("+ e.getEmail()+") - "+ e.getEdad()+" años.");
            }

            // CONTAMOS LAS FILAS
            System.out.println("Estudiantes totales: "+ estudianteRepository.count());


            // PROFESORES
            System.out.println("******** PROFESORES *********");
            Profesor profesor1 = new Profesor("Carlos Martínez", "Programación",6);
            Profesor profesor2 = new Profesor("Laura López", "Base de datos", 9);
            Profesor profesor3 = new Profesor("Marta López", "Informática",5);

            ArrayList<Profesor> lista = new ArrayList();
            lista.add(profesor1);
            lista.add(profesor2);
            lista.add(profesor3);

           // profesorRepository.saveAll(lista);
            profesorRepository.save(profesor1);
            profesorRepository.save(profesor2);
            profesorRepository.save(profesor3);

            // ACTUALIZA 1
            Profesor profeEncontrado = profesorRepository.findById(1L).orElseThrow();
            profeEncontrado.setNombreCompleto("Luís Martínez Pons");
            profeEncontrado.setEspecialidad("Danza del vientre");
            profeEncontrado.setExperienciaAnios(2);

            profesorRepository.save(profeEncontrado);

            // BORRAR
            profesorRepository.deleteById(3L);

            for (Profesor p : profesorRepository.findAll()){
                System.out.println("- ID: "+p.getId()+ " - "+ p.getNombreCompleto()+ " ("+ p.getEspecialidad()+") - "+ p.getExperienciaAnios()+" años.");
            }

            for (Profesor p : profesorRepository.findByNombreCompleto("Luís Martínez Pons")){
                System.out.println("- ID: "+p.getId()+ " - "+ p.getNombreCompleto()+ " ("+ p.getEspecialidad()+") - "+ p.getExperienciaAnios()+" años.");
            }




        };
    }
}
