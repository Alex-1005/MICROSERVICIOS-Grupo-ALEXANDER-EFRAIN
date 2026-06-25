package com.practica.svc_prestamos.infrastructure.controller;


import com.practica.svc_prestamos.domain.model.Prestamo;
import com.practica.svc_prestamos.domain.ports.input.PrestamoUseCase;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    private final PrestamoUseCase service;

    public PrestamoController(
            PrestamoUseCase service
    ) {

        this.service = service;
    }

    @PostMapping

    public Prestamo guardar(
            @RequestBody Prestamo prestamo
    ) {

        return service.guardarPrestamo(
                prestamo
        );
    }

    @GetMapping("/{id}")

    public Prestamo obtener(
            @PathVariable Long id
    ) {

        return service.obtenerPrestamo(
                id
        );
    }
}
