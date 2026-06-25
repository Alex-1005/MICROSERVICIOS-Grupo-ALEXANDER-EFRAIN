package com.practica.svc_catalogo.domain.ports.output;

import com.practica.svc_catalogo.domain.model.Libro;

public interface LibroRepositoryPort {

    Libro buscarPorIsbn(String isbn);

    Libro guardar(Libro libro);
}
