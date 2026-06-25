package com.practica.svc_miembros.infrastructure.repository;


import com.practica.svc_miembros.domain.model.Miembro;
import com.practica.svc_miembros.domain.ports.output.MiembroRepositoryPort;
import com.practica.svc_miembros.infrastructure.entity.MiembroEntity;
import org.springframework.stereotype.Repository;

@Repository
public class MiembroRepositoryAdapter implements MiembroRepositoryPort {

    private final JpaMiembroRepository jpa;

    public MiembroRepositoryAdapter(
            JpaMiembroRepository jpa
    ){

        this.jpa = jpa;
    }

    @Override

    public Miembro buscarPorId(
            Long id
    ){

        return jpa.findById(id)

                .map(this::convertir)

                .orElse(null);
    }

    @Override

    public Miembro guardar(
            Miembro miembro
    ){

        MiembroEntity entity =
                convertir(miembro);

        jpa.save(entity);

        return miembro;
    }

    private Miembro convertir(
            MiembroEntity e
    ){

        Miembro m = new Miembro();

        m.setId(e.getId());

        m.setNombre(e.getNombre());

        m.setApellido(e.getApellido());

        m.setEmail(e.getEmail());

        m.setTelefono(e.getTelefono());

        m.setActivo(e.getActivo());

        return m;
    }

    private MiembroEntity convertir(
            Miembro m
    ){

        MiembroEntity e =
                new MiembroEntity();

        e.setId(m.getId());

        e.setNombre(m.getNombre());

        e.setApellido(m.getApellido());

        e.setEmail(m.getEmail());

        e.setTelefono(m.getTelefono());

        e.setActivo(m.getActivo());

        return e;
    }
}
