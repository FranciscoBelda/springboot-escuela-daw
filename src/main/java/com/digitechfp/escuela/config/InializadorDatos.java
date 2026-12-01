package com.digitechfp.escuela.config;

import com.digitechfp.escuela.entity.Estudiante;
import com.digitechfp.escuela.repository.EstudianteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Optional;

@Configuration
public class InializadorDatos {

    @Bean
    CommandLineRunner initData(EstudianteRepository estudianteRepository){
        return args -> {
            // Vamos a crear un estudiante y lo vamos a guardar
            Estudiante estudiante1 = new Estudiante("Paco","paco@perfumerias.com",32);
            Estudiante estudiante2 = new Estudiante("Laura","laura@losmisterios.com",32);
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


        };
    }
}
