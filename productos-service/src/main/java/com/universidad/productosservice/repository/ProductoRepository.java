package com.universidad.productosservice.repository;

import com.universidad.productosservice.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para la entidad Producto.
 * Spring Data JPA genera la implementación automáticamente.
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Sin métodos adicionales — Spring Data provee los CRUD básicos
}
