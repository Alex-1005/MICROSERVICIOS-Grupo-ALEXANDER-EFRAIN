package com.practica.svc_miembros.infrastructure.repository;

import com.practica.svc_miembros.infrastructure.entity.MiembroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaMiembroRepository extends JpaRepository<MiembroEntity,Long> {
}
