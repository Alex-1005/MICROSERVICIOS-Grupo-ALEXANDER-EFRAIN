package com.practica.svc_prestamos.infrastructure.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")

    public String health() {

        return "svc-prestamos funcionando";
    }
}
