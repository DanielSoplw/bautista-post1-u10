package com.universidad.productosservice;

import com.universidad.productosservice.domain.Producto;
import com.universidad.productosservice.service.ProductoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas básicas del contexto de la aplicación.
 *
 * NOTA: La cobertura es intencionalmente baja para evidenciar
 * en SonarQube que las clases ProductoController y parte de
 * ProductoService no tienen pruebas adecuadas.
 */
@SpringBootTest
class ProductosServiceApplicationTests {

    @Autowired
    private ProductoService productoService;

    /**
     * Verifica que el contexto de Spring carga correctamente.
     */
    @Test
    void contextLoads() {
        assertNotNull(productoService);
    }

    /**
     * Prueba que listar() retorna una lista (puede estar vacía).
     */
    @Test
    void listarRetornaLista() {
        var lista = productoService.listar();
        assertNotNull(lista);
    }

    /**
     * Prueba mínima de procesarProducto con datos válidos.
     * No cubre todos los caminos de validación (cobertura baja intencional).
     */
    @Test
    void procesarProductoValido() {
        Producto p = productoService.procesarProducto(
                "Laptop", 1500.0, 10, null, true, null
        );
        assertNotNull(p.getId());
        assertEquals("Laptop", p.getNombre());
    }

    /**
     * Prueba que nombre vacío lanza excepción.
     * (Solo cubre 1 de los 5 caminos de validación — cobertura baja intencional)
     */
    @Test
    void procesarProductoNombreVacioLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () ->
                productoService.procesarProducto("", 100.0, 5, null, true, null)
        );
    }
}
