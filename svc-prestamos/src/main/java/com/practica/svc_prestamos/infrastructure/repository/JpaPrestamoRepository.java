package com.practica.svc_prestamos.infrastructure.repository;

import com.practica.svc_prestamos.infrastructure.entity.PrestamoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaPrestamoRepository extends JpaRepository<PrestamoEntity,Long> {
}
