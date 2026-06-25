package com.practica.svc_prestamos.application.usecase;


import com.practica.svc_prestamos.domain.model.Prestamo;
import com.practica.svc_prestamos.domain.ports.input.PrestamoUseCase;
import com.practica.svc_prestamos.domain.ports.output.PrestamoRepositoryPort;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class PrestamoService implements PrestamoUseCase {

    private final PrestamoRepositoryPort repository;

    private final RedisTemplate<String, Object> redis;

    public PrestamoService(
            PrestamoRepositoryPort repository,
            RedisTemplate<String, Object> redis
    ) {

        this.repository = repository;

        this.redis = redis;
    }

    @Override
    public Prestamo obtenerPrestamo(Long id) {

        String key = "prestamo:" + id;

        Prestamo cache =
                (Prestamo) redis.opsForValue()
                        .get(key);

        if (cache != null) {

            System.out.println(
                    "CACHE Redis (~2ms)"
            );

            return cache;
        }

        Prestamo prestamo =
                repository.buscarPorId(id);

        if (prestamo != null) {

            redis.opsForValue()
                    .set(
                            key,
                            prestamo,
                            60,
                            TimeUnit.SECONDS
                    );

            System.out.println(
                    "BASE DE DATOS (~80ms)"
            );
        }

        return prestamo;
    }

    @Override
    public Prestamo guardarPrestamo(
            Prestamo prestamo
    ) {

        repository.guardar(prestamo);

        return prestamo;
    }
}
