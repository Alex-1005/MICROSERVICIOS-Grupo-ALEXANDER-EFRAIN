package com.practica.svc_miembros.infrastructure.controller;


import com.practica.svc_miembros.domain.model.Miembro;
import com.practica.svc_miembros.domain.ports.input.MiembroUseCase;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/miembros")
public class MiembroController {

    private final MiembroUseCase service;

    public MiembroController(
            MiembroUseCase service
    ){

        this.service = service;
    }

    @PostMapping

    public Miembro guardar(
            @RequestBody Miembro miembro
    ){

        return service.guardarMiembro(
                miembro
        );
    }

    @GetMapping("/{id}")

    public Miembro obtener(
            @PathVariable Long id
    ){

        return service.obtenerMiembro(
                id
        );
    }
}
