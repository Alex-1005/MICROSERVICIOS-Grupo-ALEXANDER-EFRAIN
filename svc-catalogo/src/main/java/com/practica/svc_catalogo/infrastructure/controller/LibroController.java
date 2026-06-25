package com.practica.svc_catalogo.infrastructure.controller;


import com.practica.svc_catalogo.domain.model.Libro;
import com.practica.svc_catalogo.domain.ports.input.LibroUseCase;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibroUseCase service;

    public LibroController(
            LibroUseCase service
    ) {

        this.service = service;

    }

    @PostMapping

    public Libro guardar(
            @RequestBody Libro libro
    ) {

        return service.guardarLibro(libro);

    }

    @GetMapping("/{isbn}")

    public Libro obtener(
            @PathVariable String isbn
    ) {

        return service.obtenerLibro(isbn);

    }
}
