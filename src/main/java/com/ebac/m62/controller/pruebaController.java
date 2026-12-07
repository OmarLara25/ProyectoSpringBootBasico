package com.ebac.m62.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class pruebaController {

    @GetMapping("/hola")
    public String hola() {
        System.out.println("Pruebas de API CONTROLLER");
        return "¡Hola! Mi primera API con Spring Boot";
    }

    @GetMapping("/saludo/{nombre}")
    public String saludo(@PathVariable String nombre){
        System.out.println("Hola " + nombre);
        return "¡Hola " + nombre + "! Bienvenido a SpringBoot";
    }
}
