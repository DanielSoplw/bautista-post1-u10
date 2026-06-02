package com.universidad.productosservice.domain;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Entidad JPA que representa un Producto.
 *
 * PROBLEMAS DE CALIDAD INTENCIONALES (para análisis SonarQube):
 * - Bug: 'nombre' no tiene @Column(nullable=false) → podría guardarse nulo en BD
 * - Code Smell: lógica de negocio en entidad JPA (viola Single Responsibility)
 * - Code Smell: complejidad ciclomática alta en getEstado() (muchos if-else)
 * - Code Smell: rama inalcanzable al final de getEstado()
 */
@Entity
@Data
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;  // Bug: sin @Column(nullable=false)

    private Double precio;

    private Integer stock;

    /**
     * Code Smell: método con lógica de negocio dentro de una entidad JPA.
     * Esta lógica debería estar en un Service o en un objeto de valor separado.
     * Además, la complejidad ciclomática es innecesariamente alta.
     *
     * @return estado del stock como String
     */
    public String getEstado() {
        if (stock == null) return "DESCONOCIDO"; // Bug potencial: stock podría ser null
        if (stock == 0) return "AGOTADO";
        if (stock > 0 && stock <= 5) return "BAJO";
        if (stock > 5 && stock <= 20) return "NORMAL";
        if (stock > 20 && stock <= 50) return "ALTO";
        if (stock > 50 && stock <= 100) return "MUY_ALTO";
        if (stock > 100) return "EXCEDENTE";
        return "DESCONOCIDO"; // Code Smell: rama inalcanzable (dead code)
    }
}
