package com.practica.svc_miembros.domain.ports.input;

import com.practica.svc_miembros.domain.model.Miembro;

public interface MiembroUseCase {

    Miembro guardarMiembro(Miembro miembro);

    Miembro obtenerMiembro(Long id);
}
