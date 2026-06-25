package com.practica.svc_catalogo.infrastructure.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")

    public String health() {

        return "svc-catalogo funcionando";

    }
}
