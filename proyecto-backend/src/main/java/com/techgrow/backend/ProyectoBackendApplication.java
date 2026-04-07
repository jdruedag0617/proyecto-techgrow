package com.techgrow.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ProyectoBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProyectoBackendApplication.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "¡Bienvenido a Proyecto TechGrow Backend!";
    }

    @GetMapping("/api/health")
    public String health() {
        return "{\"status\":\"UP\"}";
    }
}
