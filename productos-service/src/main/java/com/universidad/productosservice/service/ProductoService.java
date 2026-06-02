package com.universidad.productosservice.service;

import com.universidad.productosservice.domain.Producto;
import com.universidad.productosservice.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio para operaciones sobre Producto.
 *
 * PROBLEMAS DE CALIDAD INTENCIONALES (para análisis SonarQube):
 * - Code Smell: inyección por campo (@Autowired) en vez de inyección por constructor
 * - Code Smell: nombre de variable genérico 'repo' (poca expresividad)
 * - Code Smell: método largo con múltiples responsabilidades (alta complejidad ciclomática)
 * - Code Smell: comparación con n.equals("") en lugar de n.isBlank()
 * - Code Smell: comentario TODO sin implementar
 * - Bug: buscar() retorna null en vez de lanzar excepción controlada
 */
@Service
public class ProductoService {

    // Code Smell: inyección por campo; debería ser inyección por constructor
    // Code Smell: nombre 'repo' es genérico y poco expresivo
    @Autowired
    private ProductoRepository repo;

    /**
     * Code Smell: método con demasiadas responsabilidades y parámetros.
     * Validaciones, construcción del objeto y persistencia deberían estar separadas.
     * La complejidad ciclomática supera el umbral recomendado (> 10).
     *
     * @param n       nombre del producto
     * @param p       precio
     * @param s       stock inicial
     * @param cat     categoría (sin implementar)
     * @param activo  indica si el producto está activo (sin usar)
     * @param proveedor nombre del proveedor (sin implementar)
     * @return Producto guardado en base de datos
     */
    public Producto procesarProducto(String n, Double p, Integer s,
                                     String cat, boolean activo, String proveedor) {
        Producto producto = new Producto();

        // Code Smell: debería usar n.isBlank() en lugar de n.equals("")
        if (n == null || n.equals("")) {
            throw new IllegalArgumentException("nombre requerido");
        }
        if (p == null) {
            throw new IllegalArgumentException("precio requerido");
        } else if (p <= 0) {
            throw new IllegalArgumentException("precio invalido");
        } else if (p > 999999) {
            throw new IllegalArgumentException("precio excesivo");
        }
        if (s == null || s < 0) {
            throw new IllegalArgumentException("stock invalido");
        }

        producto.setNombre(n);
        producto.setPrecio(p);
        producto.setStock(s);

        // TODO: implementar lógica de categoría y proveedor
        return repo.save(producto);
    }

    /**
     * Retorna todos los productos registrados.
     *
     * @return lista de productos
     */
    public List<Producto> listar() {
        return repo.findAll();
    }

    /**
     * Bug: retorna null cuando el producto no existe en lugar de lanzar
     * una excepción controlada (ej. ResourceNotFoundException o NoSuchElementException).
     * El llamador deberá verificar null manualmente, lo cual es propenso a NullPointerException.
     *
     * @param id identificador del producto
     * @return Producto encontrado, o null si no existe
     */
    public Producto buscar(Long id) {
        return repo.findById(id).orElse(null); // Bug: retorna null
    }
}
