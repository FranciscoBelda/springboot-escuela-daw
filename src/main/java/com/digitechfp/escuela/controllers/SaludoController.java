package com.digitechfp.escuela.controllers;

import com.digitechfp.escuela.dto.Persona;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {

    @GetMapping()
    public String saludar(@RequestParam(value = "nombre", defaultValue = "Caracola") String nombre){
        return "Hola " + nombre + "!";
    }

    @GetMapping("/inicio")
    public String inicio(@RequestParam(value = "apellido", defaultValue = "Belda") String nombre){
        return "Iniciamos el curso, don " + nombre + "!";
    }

    @GetMapping("/suma")
    public String suma(@RequestParam(value = "a", defaultValue = "1") int a,
                       @RequestParam(value = "b", defaultValue = "1") int b){
        return "El resultado de la suma es: " + (a+b);
    }
    @GetMapping("/info")
    public Persona info(@RequestParam(value = "edad", defaultValue = "18") int edad,
                       @RequestParam(value = "nombre", defaultValue = "John Doe") String nombre){
        return new Persona(nombre, edad);
    }
}
