package com.practica.svc_prestamos.infrastructure.repository;


import com.practica.svc_prestamos.domain.model.Prestamo;
import com.practica.svc_prestamos.domain.ports.output.PrestamoRepositoryPort;
import com.practica.svc_prestamos.infrastructure.entity.PrestamoEntity;
import org.springframework.stereotype.Repository;

@Repository
public class PrestamoRepositoryAdapter implements PrestamoRepositoryPort {

    private final JpaPrestamoRepository jpa;

    public PrestamoRepositoryAdapter(
            JpaPrestamoRepository jpa
    ){

        this.jpa=jpa;
    }

    @Override

    public Prestamo buscarPorId(
            Long id
    ){

        return jpa.findById(id)

                .map(this::convertir)

                .orElse(null);
    }

    @Override

    public Prestamo guardar(
            Prestamo prestamo
    ){

        PrestamoEntity entity=

                convertir(prestamo);

        jpa.save(entity);

        return prestamo;
    }

    private Prestamo convertir(
            PrestamoEntity e
    ){

        Prestamo p=new Prestamo();

        p.setId(e.getId());

        p.setIsbn(e.getIsbn());

        p.setMiembroId(e.getMiembroId());

        p.setFechaPrestamo(e.getFechaPrestamo());

        p.setFechaDevolucion(e.getFechaDevolucion());

        p.setEstado(e.getEstado());

        return p;
    }

    private PrestamoEntity convertir(
            Prestamo p
    ){

        PrestamoEntity e=

                new PrestamoEntity();

        e.setId(p.getId());

        e.setIsbn(p.getIsbn());

        e.setMiembroId(p.getMiembroId());

        e.setFechaPrestamo(p.getFechaPrestamo());

        e.setFechaDevolucion(p.getFechaDevolucion());

        e.setEstado(p.getEstado());

        return e;
    }

}
