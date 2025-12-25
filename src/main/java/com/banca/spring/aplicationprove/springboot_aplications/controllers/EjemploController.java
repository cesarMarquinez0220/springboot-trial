package com.banca.spring.aplicationprove.springboot_aplications.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class EjemploController {

    
    @GetMapping("/detalles_informacion")

    
    public String info(Model model) {
        model.addAttribute("titulo","Servidor en linea");
        model.addAttribute("ip","22222.222.22.22");
        model.addAttribute("pais","Panama");

        return "detalles_informacion";
    }

    //rest controller manejo 

}
