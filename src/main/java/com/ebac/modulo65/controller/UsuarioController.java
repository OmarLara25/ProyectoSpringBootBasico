package com.ebac.modulo65.controller;

import com.ebac.modulo65.dto.Usuario;
import com.ebac.modulo65.service.UsuarioService;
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
public class UsuarioController {

    @Autowired
    UsuarioService usuarioService;

    @GetMapping("/usuarios")
    public ResponseWrapper<List<Usuario>> obtenerUsuarios() {

        log.info("Obteniendo listado de usuarios");

        List<Usuario> usuarioList = usuarioService.obtenerUsuarios();


        ResponseEntity<List<Usuario>> responseEntity =
                ResponseEntity.ok(usuarioList);

        log.info("Se encontraron {} usuarios", usuarioList.size());

        return new ResponseWrapper<>( true, "Listado de usuarios", responseEntity  );
    }

    @GetMapping("/usuarios/{id}")
    public ResponseWrapper<Usuario> obtenerUsuarioPorId(
            @PathVariable Long id) {

        log.info("Obteniendo usuario por ID: {}", id);

        try {

            Optional<Usuario> usuarioOptional =
                    usuarioService.obtenerUsuarioPorId(id);

            if (usuarioOptional.isPresent()) {

                log.info("Usuario encontrado con ID: {}", id);

                ResponseEntity<Usuario> responseEntity =
                        ResponseEntity.ok(usuarioOptional.get());

                return new ResponseWrapper<>(true, "Información del usuario " + id, responseEntity);

            } else {

                log.warn("No existe el usuario con ID: {}", id);

                ResponseEntity<Usuario> responseEntity =
                        ResponseEntity.notFound().build();

                return new ResponseWrapper<>(false, "El usuario indicado no existe", responseEntity );
            }

        } catch (Exception e) {

            log.error("Error al consultar usuario {}: {}", id, e.getMessage());

            return new ResponseWrapper<>( false, e.getMessage(), ResponseEntity.badRequest().build() );
        }
    }

    @PostMapping("/usuarios")
    public ResponseWrapper<Usuario> crearUsuario(
            @RequestBody Usuario usuario) {

        log.info("Iniciando creación de usuario");

        try {

            Usuario usuarioCreado = usuarioService.crearUsuario(usuario);

            ResponseEntity<Usuario> responseEntity =
                    ResponseEntity.created(
                            new URI("http://localhost/usuarios/" +
                                    usuarioCreado.getIdUsuario())
                    ).body(usuarioCreado);

            log.info("Usuario creado correctamente con ID: {}",
                    usuarioCreado.getIdUsuario());

            return new ResponseWrapper<>( true, "Usuario creado exitosamente", responseEntity );

        } catch (Exception e) {

            log.error("Error al crear usuario: {}", e.getMessage());

            ResponseEntity<Usuario> responseEntity =
                    ResponseEntity.badRequest().build();

            return new ResponseWrapper<>( false, e.getMessage(), responseEntity );
        }
    }

    @PutMapping("/usuarios/{id}")
    public ResponseWrapper<Usuario> actualizarUsuario( @PathVariable Long id, @RequestBody Usuario usuarioActualizado) {

        log.info("Iniciando actualización del usuario con ID: {}", id);

        try {

            Optional<Usuario> usuarioOptional =
                    usuarioService.obtenerUsuarioPorId(id);

            if (usuarioOptional.isEmpty()) {

                log.warn("No existe el usuario que se intenta actualizar: {}", id);

                return new ResponseWrapper<>(
                        false,
                        "El usuario indicado no existe",
                        ResponseEntity.notFound().build()
                );
            }

            usuarioActualizado.setIdUsuario(
                    usuarioOptional.get().getIdUsuario());

            usuarioService.actualizarUsuario(usuarioActualizado);

            ResponseEntity<Usuario> responseEntity =
                    ResponseEntity.ok(usuarioActualizado);

            log.info("Usuario actualizado correctamente. ID: {}", id);

            return new ResponseWrapper<>( true, "Usuario actualizado correctamente", responseEntity );

        } catch (Exception e) {

            log.error("Error al actualizar usuario {}: {}", id, e.getMessage());

            return new ResponseWrapper<>( false, e.getMessage(), ResponseEntity.badRequest().build()
            );
        }
    }


    @DeleteMapping("/usuarios/{id}")
    public ResponseWrapper<Void> eliminarUsuario(
            @PathVariable Long id) {

        log.info("Iniciando eliminación del usuario con ID: {}", id);

        try {

            usuarioService.eliminarUsuario(id);

            ResponseEntity<Void> responseEntity =
                    ResponseEntity.noContent().build();

            log.info("Usuario eliminado correctamente. ID: {}", id);

            return new ResponseWrapper<>( true, "Usuario eliminado correctamente", responseEntity );

        } catch (Exception e) {

            log.error("Error al eliminar usuario {}: {}", id, e.getMessage());

            ResponseEntity<Void> responseEntity =
                    ResponseEntity.badRequest().build();

            return new ResponseWrapper<>( false, e.getMessage(), responseEntity);
        }
    }
}
