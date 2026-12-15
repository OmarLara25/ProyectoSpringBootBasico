package com.ebac.modulo65.controller;

import com.ebac.modulo65.dto.Telefono;
import com.ebac.modulo65.service.TelefonoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@Slf4j
@RestController
public class TelefonoController {

    @Autowired
    TelefonoService telefonoService;

    @GetMapping("/telefonos")
    public ResponseWrapper<List<Telefono>> obtenerTelefonos() {

        log.info("Obteniendo listado de teléfonos");

        List<Telefono> telefonos = telefonoService.obtenerTelefonos();

        ResponseEntity<List<Telefono>> responseEntity =
                ResponseEntity.ok(telefonos);

        log.info("Total de teléfonos encontrados: {}", telefonos.size());

        return new ResponseWrapper<>( true, "Listado de teléfonos", responseEntity );
    }


    @GetMapping("/telefonos/{id}")
    public ResponseWrapper<Telefono> obtenerTelefonoPorId(
            @PathVariable Long id) {

        log.info("Obteniendo teléfono por ID: {}", id);

        Optional<Telefono> telefonoOptional =
                telefonoService.obtenerTelefonoPorId(id);

        if (telefonoOptional.isPresent()) {
            log.info("Teléfono encontrado con ID: {}", id);
        } else {
            log.warn("No existe el teléfono con ID: {}", id);
        }

        ResponseEntity<Telefono> responseEntity =
                telefonoOptional.map(ResponseEntity::ok)
                        .orElseGet(() -> ResponseEntity.notFound().build());

        return new ResponseWrapper<>(
                telefonoOptional.isPresent(),
                telefonoOptional.isPresent()
                        ? "Información del teléfono " + id
                        : "El teléfono indicado no existe",
                responseEntity
        );
    }

    @PostMapping("/telefonos")
    public ResponseWrapper<Telefono> crearTelefono(
            @RequestBody Telefono telefono) {

        log.info("Iniciando creación de teléfono");

        try {

            Telefono telefonoCreado =
                    telefonoService.crearTelefono(telefono);

            ResponseEntity<Telefono> responseEntity =
                    ResponseEntity.created(
                            new URI("http://localhost/telefonos/" +
                                    telefonoCreado.getIdTelefono())
                    ).body(telefonoCreado);

            log.info("Teléfono creado correctamente con ID: {}",
                    telefonoCreado.getIdTelefono());

            return new ResponseWrapper<>(
                    true,
                    "Teléfono creado exitosamente",
                    responseEntity
            );

        } catch (Exception e) {

            log.error("Error al crear teléfono: {}", e.getMessage());

            ResponseEntity<Telefono> responseEntity =
                    ResponseEntity.badRequest().build();

            return new ResponseWrapper<>(
                    false,
                    e.getMessage(),
                    responseEntity
            );
        }
    }

    @PutMapping("/telefonos/{id}")
    public ResponseWrapper<Telefono> actualizarTelefono( @PathVariable Long id, @RequestBody Telefono telefonoActualizado) {

        log.info("Iniciando actualización de teléfono con ID: {}", id);

        try {

            Optional<Telefono> telefonoOptional =
                    telefonoService.obtenerTelefonoPorId(id);

            if (telefonoOptional.isPresent()) {

                telefonoActualizado.setIdTelefono(
                        telefonoOptional.get().getIdTelefono());

                telefonoService.actualizarTelefono(telefonoActualizado);

                ResponseEntity<Telefono> responseEntity =
                        ResponseEntity.ok(telefonoActualizado);

                log.info("Teléfono actualizado correctamente. ID: {}", id);

                return new ResponseWrapper<>(
                        true,
                        "Teléfono actualizado correctamente",
                        responseEntity
                );

            } else {

                log.warn("No existe el teléfono que se intenta actualizar: {}", id);

                ResponseEntity<Telefono> responseEntity =
                        ResponseEntity.notFound().build();

                return new ResponseWrapper<>(
                        false,
                        "El teléfono indicado no existe",
                        responseEntity
                );
            }

        } catch (Exception e) {

            log.error("Error al actualizar teléfono {}: {}", id, e.getMessage());

            return new ResponseWrapper<>(
                    false,
                    e.getMessage(),
                    ResponseEntity.badRequest().build()
            );
        }
    }
    @DeleteMapping("/telefonos/{id}")
    public ResponseWrapper<Void> eliminarTelefono(
            @PathVariable Long id) {

        log.info("Iniciando eliminación de teléfono con ID: {}", id);

        try {

            telefonoService.eliminarTelefono(id);

            ResponseEntity<Void> responseEntity =
                    ResponseEntity.noContent().build();

            log.info("Teléfono eliminado correctamente. ID: {}", id);

            return new ResponseWrapper<>(
                    true,
                    "Teléfono eliminado correctamente",
                    responseEntity
            );

        } catch (Exception e) {

            log.error("Error al eliminar teléfono {}: {}", id, e.getMessage());

            return new ResponseWrapper<>(
                    false,
                    e.getMessage(),
                    ResponseEntity.badRequest().build()
            );
        }
    }
}
