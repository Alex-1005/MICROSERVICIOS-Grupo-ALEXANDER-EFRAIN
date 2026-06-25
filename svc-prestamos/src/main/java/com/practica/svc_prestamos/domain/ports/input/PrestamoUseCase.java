package com.practica.svc_prestamos.domain.ports.input;

import com.practica.svc_prestamos.domain.model.Prestamo;

public interface PrestamoUseCase {

    Prestamo guardarPrestamo(Prestamo prestamo);

    Prestamo obtenerPrestamo(Long id);
}
