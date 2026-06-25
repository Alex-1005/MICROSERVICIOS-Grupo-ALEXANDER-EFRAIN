package com.practica.svc_catalogo.infrastructure.repository;

import com.practica.svc_catalogo.infrastructure.entity.LibroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaLibroRepository extends JpaRepository<LibroEntity,String> {
}
