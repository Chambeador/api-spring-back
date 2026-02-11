package com.informatica.spring.app.springboot_aplicacion.controllers;

import com.informatica.spring.app.springboot_aplicacion.models.Empleados;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")


public class EjemploRestController {    
    @GetMapping("/detalles_info2")
    
    public Map<String, Object> detalles_info2(){
        Empleados empleado1 = new Empleados("Miguel","Condori","SC","Dev",21,70774548,1);
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("empleado", empleado1);
        return respuesta;
    }
}
