package com.ejemplo.registro_carros.controller;

import com.ejemplo.registro_carros.entity.Carro;
import com.ejemplo.registro_carros.service.CarroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/carros")
public class CarroController {

    private final CarroService service;

    public CarroController(CarroService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaCarros", service.listar());
        model.addAttribute("nuevoCarro", new Carro());
        return "registro_carros";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("nuevoCarro") Carro carro) {
        service.guardar(carro);
        return "redirect:/carros";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/carros";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Carro carro = service.buscarPorId(id);
        model.addAttribute("nuevoCarro", carro);
        model.addAttribute("listaCarros", service.listar());
        return "registro_carros";
    }
}
