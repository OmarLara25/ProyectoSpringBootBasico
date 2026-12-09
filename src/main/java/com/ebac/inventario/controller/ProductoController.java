package com.ebac.inventario.controller;

import com.ebac.inventario.entity.Producto;
import com.ebac.inventario.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id){

        Optional<Producto> producto = productoService.obtenerPorId(id);


        return producto
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElseGet(()-> ResponseEntity.
                        <Object>status(HttpStatus.NOT_FOUND)
                .body("No Existe Un Producto Con el ID : " + id));
    }

    @GetMapping
    public ResponseEntity<?> obtenerTodos() {

        List<Producto> productos = productoService.obtenerTodos();

        return Optional.of(productos)
                .filter(lista -> !lista.isEmpty())
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(()-> ResponseEntity.ok("No hay productos Registrados todavía."));
        //return ResponseEntity.ok(productos);
    }

    @PostMapping
    public ResponseEntity<Producto> guardarProducto(@RequestBody Producto producto){

        Producto productoGuardado = productoService.guardarProducto(producto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productoGuardado);
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarProducto(@PathVariable Long id, @RequestBody Producto productoAcualizado){

        try {
            Producto producto = productoService.actualizarProducto(id, productoAcualizado);

            return ResponseEntity.ok(producto);

        }catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());

        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id){


        try{

            productoService.eliminarProducto(id);

            return ResponseEntity.ok("Producto con ID " + id + " Eliminado Correctamente."

            );

        }catch (RuntimeException e){

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());

        }
    }



}
