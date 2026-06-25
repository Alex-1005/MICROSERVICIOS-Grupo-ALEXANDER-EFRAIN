package com.practica.svc_prestamos.domain.ports.output;

import com.practica.svc_prestamos.domain.model.Prestamo;

public interface PrestamoRepositoryPort {

    Prestamo guardar(Prestamo prestamo);

    Prestamo buscarPorId(Long id);
}
