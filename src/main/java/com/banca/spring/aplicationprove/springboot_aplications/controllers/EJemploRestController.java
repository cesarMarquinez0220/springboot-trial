package com.banca.spring.aplicationprove.springboot_aplications.controllers;
import org.springframework.web.bind.annotation.RestController;

import com.banca.spring.aplicationprove.springboot_aplications.models.Empleados;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/api")

public class EJemploRestController {
    
    @GetMapping("/detalles_informacion_rest")

    public Map<String, Object> detalles_informacion_rest() {

        Empleados empleado = new Empleados("Juan", "Perez", "Calle 123", "Desarrollador", 1, 30, 5551234);

        Map<String, Object> info = new HashMap<>();
        info.put("Empleado", empleado);


        return info;
    }

    //rest controller manejo 

}
