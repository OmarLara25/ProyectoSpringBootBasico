
package com.ebac.m63.inventario.controller;

import com.ebac.m63.inventario.entity.Producto;
import com.ebac.m63.inventario.service.ProductoService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoControllerTest {

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private ProductoController productoController;


    // Crear un producto de prueba
    private Producto crearProducto() {

        Producto producto = new Producto();

        producto.setId(1L);
        producto.setNombre("Laptop Lenovo");
        producto.setDescripcion("Laptop para desarrollo");
        producto.setPrecio(new BigDecimal("15000.00"));
        producto.setStock(10);
        producto.setCategoria("Computadoras");

        return producto;
    }


    @Test
    void obtenerPorId() {

        // Arrange
        Producto producto = crearProducto();

        when(productoService.obtenerPorId(1L))
                .thenReturn(Optional.of(producto));

        // Act
        ResponseEntity<?> respuesta =
                productoController.obtenerPorId(1L);

        // Assert
        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(producto, respuesta.getBody());

        verify(productoService, times(1))
                .obtenerPorId(1L);
    }


    @Test
    void obtenerTodos() {

        // Arrange
        List<Producto> productos = List.of(
                crearProducto()
        );

        when(productoService.obtenerTodos())
                .thenReturn(productos);

        // Act
        ResponseEntity<?> respuesta =
                productoController.obtenerTodos();

        // Assert
        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(productos, respuesta.getBody());

        verify(productoService, times(1))
                .obtenerTodos();
    }


    @Test
    void guardarProducto() {

        // Arrange
        Producto producto = crearProducto();

        when(productoService.guardarProducto(producto))
                .thenReturn(producto);

        // Act
        ResponseEntity<Producto> respuesta =
                productoController.guardarProducto(producto);

        // Assert
        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals(producto, respuesta.getBody());

        verify(productoService, times(1))
                .guardarProducto(producto);
    }


    @Test
    void actualizarProducto() {

        // Arrange
        Producto producto = crearProducto();

        when(productoService.actualizarProducto(1L, producto))
                .thenReturn(producto);

        // Act
        ResponseEntity<?> respuesta =
                productoController.actualizarProducto(1L, producto);

        // Assert
        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(producto, respuesta.getBody());

        verify(productoService, times(1))
                .actualizarProducto(1L, producto);
    }


    @Test
    void eliminarProducto() {

        // Arrange
        doNothing().when(productoService)
                .eliminarProducto(1L);

        // Act
        ResponseEntity<?> respuesta =
                productoController.eliminarProducto(1L);

        // Assert
        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(
                "Producto con ID 1 Eliminado Correctamente.",
                respuesta.getBody()
        );

        verify(productoService, times(1))
                .eliminarProducto(1L);
    }

}
