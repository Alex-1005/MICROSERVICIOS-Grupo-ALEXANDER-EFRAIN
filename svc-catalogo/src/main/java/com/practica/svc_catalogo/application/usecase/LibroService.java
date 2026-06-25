package com.practica.svc_catalogo.application.usecase;
import com.practica.svc_catalogo.domain.model.Libro;
import com.practica.svc_catalogo.domain.ports.input.LibroUseCase;
import com.practica.svc_catalogo.domain.ports.output.LibroRepositoryPort;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class LibroService implements LibroUseCase {

    private final LibroRepositoryPort repository;

    private final RedisTemplate<String,Object>
            redis;

    public LibroService(

            LibroRepositoryPort repository,

            RedisTemplate<String,Object>
                    redis

    ){

        this.repository=repository;

        this.redis=redis;

    }

    @Override

    public Libro obtenerLibro(
            String isbn
    ){

        String key=
                "libro:"+isbn;

        Libro cache=(Libro)
                redis.opsForValue()
                        .get(key);

        if(cache!=null){

            System.out.println(
                    "CACHE Redis (~2ms)"
            );

            return cache;
        }

        Libro libro=
                repository.buscarPorIsbn(
                        isbn
                );

        if(libro!=null){

            redis.opsForValue()
                    .set(

                            key,

                            libro,

                            60,

                            TimeUnit.SECONDS
                    );

            System.out.println(
                    "BASE DE DATOS (~80ms)"
            );
        }

        return libro;
    }

    @Override

    public Libro guardarLibro(
            Libro libro
    ){

        repository.guardar(libro);

        return libro;
    }
}
