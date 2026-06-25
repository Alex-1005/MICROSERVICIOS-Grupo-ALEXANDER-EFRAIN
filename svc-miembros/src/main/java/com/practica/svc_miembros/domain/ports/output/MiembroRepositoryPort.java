package com.practica.svc_miembros.domain.ports.output;

import com.practica.svc_miembros.domain.model.Miembro;

public interface MiembroRepositoryPort {

    Miembro guardar(Miembro miembro);

    Miembro buscarPorId(Long id);
}
