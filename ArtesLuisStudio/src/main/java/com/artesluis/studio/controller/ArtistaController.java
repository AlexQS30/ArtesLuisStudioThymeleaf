package com.artesluis.studio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.artesluis.studio.models.entity.Artista;
import com.artesluis.studio.models.service.IArtistaService;

@Controller
public class ArtistaController {
    @Autowired
    private IArtistaService artistaService;

    @GetMapping("/list")
    public String listar(Model model) {
        model.addAttribute("titulo", "Listado de Artistas");
        model.addAttribute("artistas", artistaService.findAll());
        return "list";
    }

    @GetMapping("/form")
    public String crear(Model model) {
        model.addAttribute("artista", new Artista());
        model.addAttribute("titulo", "Registro de Artista");
        return "form";
    }

    @GetMapping("/form/{id}")
    public String editar(@PathVariable(value="id") Long id, Model model) {
        Artista artista = null;
        if (id > 0) {
            artista = artistaService.findOne(id);
        } else {
            return "redirect:/list";
        }
        model.addAttribute("titulo", "Editar Artista");
        model.addAttribute("artista", artista);
        return "form";
    }

    @PostMapping("/form")
    public String guardar(Artista artista) {
        artistaService.save(artista);
        return "redirect:/list";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable(value="id") Long id) {
        if(id > 0) {
            artistaService.delete(id);
        }
        return "redirect:/list";
    }
}