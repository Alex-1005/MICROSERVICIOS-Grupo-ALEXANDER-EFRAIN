package com.practica.svc_miembros.application.usecase;


import com.practica.svc_miembros.domain.model.Miembro;
import com.practica.svc_miembros.domain.ports.input.MiembroUseCase;
import com.practica.svc_miembros.domain.ports.output.MiembroRepositoryPort;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class MiembroService implements MiembroUseCase {

    private final MiembroRepositoryPort repository;

    private final RedisTemplate<String,Object> redis;

    public MiembroService(
            MiembroRepositoryPort repository,
            RedisTemplate<String,Object> redis
    ) {

        this.repository = repository;

        this.redis = redis;
    }

    @Override
    public Miembro obtenerMiembro(Long id) {

        String key = "miembro:" + id;

        Miembro cache =
                (Miembro) redis.opsForValue().get(key);

        if(cache != null){

            return cache;
        }

        Miembro miembro =
                repository.buscarPorId(id);

        if(miembro != null){

            redis.opsForValue().set(
                    key,
                    miembro,
                    60,
                    TimeUnit.SECONDS
            );
        }

        return miembro;
    }

    @Override
    public Miembro guardarMiembro(Miembro miembro) {

        repository.guardar(miembro);

        return miembro;
    }
}
