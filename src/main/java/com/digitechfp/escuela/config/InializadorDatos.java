package com.digitechfp.escuela.config;

import com.digitechfp.escuela.entity.Estudiante;
import com.digitechfp.escuela.repository.EstudianteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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



        };
    }
}
