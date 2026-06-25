package com.practica.svc_catalogo.infrastructure.repository;

import com.practica.svc_catalogo.domain.model.Libro;
import com.practica.svc_catalogo.domain.ports.output.LibroRepositoryPort;
import com.practica.svc_catalogo.infrastructure.entity.LibroEntity;
import org.springframework.stereotype.Repository;

@Repository
public class LibroRepositoryAdapter implements LibroRepositoryPort {

    private final JpaLibroRepository jpa;

    public LibroRepositoryAdapter(
            JpaLibroRepository jpa
    ){

        this.jpa=jpa;
    }

    @Override

    public Libro buscarPorIsbn(
            String isbn
    ){

        return jpa.findById(isbn)

                .map(this::convertir)

                .orElse(null);
    }

    @Override

    public Libro guardar(
            Libro libro
    ){

        LibroEntity entity=

                convertir(libro);

        jpa.save(entity);

        return libro;
    }

    private Libro convertir(
            LibroEntity e
    ){

        Libro libro=

                new Libro();

        libro.setIsbn(
                e.getIsbn()
        );

        libro.setTitulo(
                e.getTitulo()
        );

        libro.setAutor(
                e.getAutor()
        );

        libro.setGenero(
                e.getGenero()
        );

        libro.setAnioPublicacion(
                e.getAnioPublicacion()
        );

        libro.setDisponible(
                e.getDisponible()
        );

        libro.setCopiasTotales(
                e.getCopiasTotales()
        );

        libro.setCopiasDisponibles(
                e.getCopiasDisponibles()
        );

        return libro;
    }

    private LibroEntity convertir(
            Libro l
    ){

        LibroEntity entity=

                new LibroEntity();

        entity.setIsbn(
                l.getIsbn()
        );

        entity.setTitulo(
                l.getTitulo()
        );

        entity.setAutor(
                l.getAutor()
        );

        entity.setGenero(
                l.getGenero()
        );

        entity.setAnioPublicacion(
                l.getAnioPublicacion()
        );

        entity.setDisponible(
                l.getDisponible()
        );

        entity.setCopiasTotales(
                l.getCopiasTotales()
        );

        entity.setCopiasDisponibles(
                l.getCopiasDisponibles()
        );

        return entity;
    }
}
