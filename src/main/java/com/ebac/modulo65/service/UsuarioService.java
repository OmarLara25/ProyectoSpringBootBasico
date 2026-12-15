package com.ebac.modulo65.service;

import com.ebac.modulo65.dto.Usuario;
import com.ebac.modulo65.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository usuarioRepository;

    // Crear usuario
    public Usuario crearUsuario(Usuario usuario) throws Exception {
        log.info("Iniciando registro de usuario");


        // Validar que el usuario no sea nulo
        if (usuario == null) {
            log.warn("No se puede registrar un usuario nulo");
            throw new Exception("La información del usuario es obligatoria");
        }

        // Validar nombre
        if (usuario.getNombre() == null ||
                usuario.getNombre().trim().isEmpty()) {
            log.warn("Intento de registro con nombre vacío");
            throw new Exception("El nombre del usuario es obligatorio");
        }

        // Validar longitud del nombre
        if (usuario.getNombre().trim().length() < 3) {
            throw new Exception("El nombre debe contener al menos 3 caracteres");
        }

        // Validar edad
        if (usuario.getEdad() < 18) {
            log.warn("Intento de registro de usuario menor de edad");
            throw new Exception("No se permiten usuarios menores de 18 años");
        }

        // Guardar usuario
        usuario.setNombre(usuario.getNombre().trim());

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        log.info("Usuario registrado correctamente con ID: {}",
                usuarioGuardado.getIdUsuario());

        return usuarioGuardado;


    }

    // Obtener usuario por ID
    public Optional<Usuario> obtenerUsuarioPorId(Long idUsuario) {

        log.info("Consultando usuario con ID: {}", idUsuario);

        if (idUsuario == null || idUsuario <= 0) {
            log.warn("ID de usuario inválido: {}", idUsuario);

            throw new IllegalArgumentException(
                    "El ID del usuario debe ser mayor a cero");
        } // AQUÍ termina el IF

        Optional<Usuario> usuario =
                usuarioRepository.findById(idUsuario);

        if (usuario.isPresent()) {
            log.info("Usuario encontrado con ID: {}", idUsuario);
        } else {
            log.warn("No existe un usuario con ID: {}", idUsuario);
        }

        return usuario;
    }


        // Obtener todos los usuarios
        public List<Usuario> obtenerUsuarios() {

            log.info("Consultando listado de usuarios");

            List<Usuario> usuarios = usuarioRepository.findAll();

            log.info("Total de usuarios encontrados: {}", usuarios.size());

            return usuarios;
        }

        // Actualizar usuario
        public void actualizarUsuario(Usuario usuario) {

            log.info("Iniciando actualización de usuario");

            if (usuario == null) {
                throw new IllegalArgumentException(
                        "La información del usuario es obligatoria");
            }

            if (usuario.getIdUsuario() == null ||
                    usuario.getIdUsuario() <= 0) {
                throw new IllegalArgumentException(
                        "\"El ID del usuario no puede ser cero o vacío");
            }

            if (usuario.getNombre() == null ||
                    usuario.getNombre().trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "El nombre del usuario es obligatorio");
            }

            if (usuario.getNombre().trim().length() < 3) {
                throw new IllegalArgumentException(
                        "El nombre debe contener al menos 3 caracteres");
            }

            if (usuario.getNombre().trim().length() > 100) {
                throw new IllegalArgumentException(
                        "El nombre no puede superar los 100 caracteres");
            }

            if (usuario.getEdad() < 18) {
                throw new IllegalArgumentException(
                        "No se permiten usuarios menores de 18 años");
            }

            // Verificar que el usuario exista
            Optional<Usuario> usuarioExistente =
                    usuarioRepository.findById(usuario.getIdUsuario());

            if (usuarioExistente.isEmpty()) {
                log.warn("No se puede actualizar. Usuario inexistente: {}",
                        usuario.getIdUsuario());

                throw new IllegalArgumentException(
                        "El usuario indicado no existe");
            }

            // Actualizar información del usuario existente
            Usuario usuarioActual = usuarioExistente.get();

            usuarioActual.setNombre(usuario.getNombre().trim());
            usuarioActual.setEdad(usuario.getEdad());

            usuarioRepository.save(usuarioActual);

            log.info("Usuario actualizado correctamente. ID: {}",
                    usuario.getIdUsuario());
        }

        // Eliminar usuario
        public void eliminarUsuario(Long id) {

            log.info("Iniciando eliminación de usuario con ID: {}", id);

            if (id == null || id <= 0) {
                throw new IllegalArgumentException(
                        "El ID del usuario debe ser mayor a cero");
            }

            // Verificar que el usuario exista
            Optional<Usuario> usuario = usuarioRepository.findById(id);

            if (usuario.isEmpty()) {
                log.warn("No se puede eliminar. Usuario inexistente: {}", id);

                throw new IllegalArgumentException(
                        "El usuario indicado no existe");
            }

            usuarioRepository.delete(usuario.get());

            log.info("Usuario eliminado correctamente. ID: {}", id);
        }
}
