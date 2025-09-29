package com.artesluis.ArtesLuisStudio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String verInicio() {
        return "index"; // Muestra index.html
    }

    @GetMapping("/nosotros")
    public String verNosotros() {
        return "nosotros"; // Muestra nosotros.html
    }

    @GetMapping("/mision")
    public String verMision() {
        return "mision"; // Muestra mision.html
    }

    @GetMapping("/portafolio")
    public String verPortafolio() {
        return "portafolio"; // Muestra portafolio.html
    }

    @GetMapping("/enlace")
    public String verEnlace() {
        return "enlace"; // Muestra enlace.html (la galería detallada)
    }

    @GetMapping("/planes")
    public String verPlanes() {
        return "planes"; // Muestra planes.html
    }

    @GetMapping("/contacto")
    public String verContacto() {
        return "contacto"; // Muestra contacto.html
    }

    /**
     * Procesa los datos enviados desde el formulario de contacto.
     */
    @PostMapping("/contacto/enviar")
    public String procesarFormulario(
            @RequestParam("nombres") String nombres,
            @RequestParam("celular") String celular,
            @RequestParam("email") String email,
            @RequestParam("plan") String plan) {

        // Imprimimos los datos en la consola para verificar que llegan.
        System.out.println("--- Nuevo Mensaje de Contacto ---");
        System.out.println("Nombre: " + nombres);
        System.out.println("Celular: " + celular);
        System.out.println("Email: " + email);
        System.out.println("Plan: " + plan);
        System.out.println("---------------------------------");
        
        // Redirigimos al usuario de vuelta a la página de contacto con un mensaje de éxito.
        return "redirect:/contacto?exito";
    }
}