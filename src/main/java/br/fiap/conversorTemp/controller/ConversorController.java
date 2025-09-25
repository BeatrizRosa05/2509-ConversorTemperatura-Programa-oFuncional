package br.fiap.conversorTemp.controller;

import br.fiap.conversorTemp.service.ConversorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class ConversorController {
    private final ConversorService service;

    public ConversorController(ConversorService service){
        this.service = service;
    }
    @PostMapping("/converter")
    public String converter (@RequestParam double celsius, Model model){
        double fahrenheit = service.paraFahrenheit(celsius);
        model.addAttribute("celsius",celsius);
        model.addAttribute("f", fahrenheit);
        return "index";
    }
}


