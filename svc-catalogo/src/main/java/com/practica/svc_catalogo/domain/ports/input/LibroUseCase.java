package com.practica.svc_catalogo.domain.ports.input;

import com.practica.svc_catalogo.domain.model.Libro;

public interface LibroUseCase {

    Libro obtenerLibro(String isbn);

    Libro guardarLibro(Libro libro);
}
