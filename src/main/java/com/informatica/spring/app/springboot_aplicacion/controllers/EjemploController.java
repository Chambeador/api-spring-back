package com.informatica.spring.app.springboot_aplicacion.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class EjemploController {
    
    @GetMapping("/detalles_info")
    
    public String info(Model model){
        model.addAttribute("Titulo", "Servidor en linea");
        model.addAttribute("Servidor", "sexito 23 7");
        model.addAttribute("Ip", "sexito 23 7");
        return "detalles_info";
    }
}
