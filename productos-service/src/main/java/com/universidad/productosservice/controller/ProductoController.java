package com.universidad.productosservice.controller;

import com.universidad.productosservice.domain.Producto;
import com.universidad.productosservice.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para el recurso Producto.
 *
 * PROBLEMAS DE CALIDAD INTENCIONALES:
 * - Code Smell: inyección por campo en vez de constructor
 * - Bug: GET /productos/{id} no maneja el caso de producto no encontrado (null → NPE)
 */
@RestController
@RequestMapping("/productos")
public class ProductoController {

    // Code Smell: debería inyectarse por constructor
    @Autowired
    private ProductoService productoService;

    /**
     * Lista todos los productos.
     */
    @GetMapping
    public List<Producto> listar() {
        return productoService.listar();
    }

    /**
     * Crea un nuevo producto.
     * Bug: no valida que el body no sea null antes de usarlo.
     */
    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        // Bug: usa nombres de parámetros de una sola letra → ilegible
        return productoService.procesarProducto(
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock(),
                null,   // categoría no implementada
                true,   // activo por defecto
                null    // proveedor no implementado
        );
    }

    /**
     * Busca un producto por id.
     * Bug: si buscar() retorna null, llamar a ResponseEntity.ok(null) no
     * lanza error aquí, pero el llamador recibirá un 200 con body null,
     * lo cual es incorrecto semánticamente (debería ser 404).
     */
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscar(@PathVariable Long id) {
        Producto p = productoService.buscar(id); // Bug: p puede ser null
        return ResponseEntity.ok(p);             // Bug: debería ser 404 si p == null
    }
}
