package com.ebac.modulo65.service;

import com.ebac.modulo65.dto.Telefono;
import com.ebac.modulo65.dto.Usuario;
import com.ebac.modulo65.repository.TelefonoRepository;
import com.ebac.modulo65.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class TelefonoService {

    @Autowired
    TelefonoRepository telefonoRepository;

    @Autowired
    UsuarioRepository usuarioRepository;

    // Crear teléfono
    public Telefono crearTelefono(Telefono telefono) throws Exception {

        log.info("Iniciando registro de teléfono");

        // Validar que el teléfono no sea nulo
        if (telefono == null) {
            throw new Exception("La información del teléfono es obligatoria");
        }

        // Validar tipo de teléfono
        if (telefono.getTipoTelefono() == null ||
                telefono.getTipoTelefono().trim().isEmpty()) {
            throw new Exception("El tipo de teléfono es obligatorio");
        }

        if (telefono.getTipoTelefono().trim().length() > 10) {
            throw new Exception(
                    "El tipo de teléfono no puede superar los 10 caracteres");
        }

        // Validar lada
        if (telefono.getLada() < 10 || telefono.getLada() > 99) {
            throw new Exception("La lada debe contener exactamente 2 dígitos");
        }

        // Validar número
        if (telefono.getNumero() == null ||
                telefono.getNumero().trim().isEmpty()) {
            throw new Exception("El número de teléfono es obligatorio");
        }

        if (!telefono.getNumero().matches("[0-9]{7,15}")) {
            throw new Exception(
                    "El número debe contener entre 7 y 10 dígitos");
        }

        // Validar que exista el usuario relacionado
        if (telefono.getUsuario() == null ||
                telefono.getUsuario().getIdUsuario() == null) {
            throw new Exception(
                    "Debe proporcionar el ID del usuario relacionado");
        }

        Long idUsuario = telefono.getUsuario().getIdUsuario();

        Optional<Usuario> usuarioOptional =
                usuarioRepository.findById(idUsuario);

        if (usuarioOptional.isEmpty()) {
            log.warn("No existe el usuario con ID: {}", idUsuario);

            throw new Exception(
                    "No existe un usuario con el ID indicado: " + idUsuario);
        }

        // Asociar el teléfono con el usuario existente
        telefono.setUsuario(usuarioOptional.get());
        telefono.setTipoTelefono(telefono.getTipoTelefono().trim());

        Telefono telefonoGuardado = telefonoRepository.save(telefono);

        log.info("Teléfono registrado correctamente con ID: {}",
                telefonoGuardado.getIdTelefono());

        return telefonoGuardado;
    }

    // Obtener teléfono por ID
    public Optional<Telefono> obtenerTelefonoPorId(Long idTelefono) {

        log.info("Consultando teléfono con ID: {}", idTelefono);

        if (idTelefono == null || idTelefono <= 0) {
            throw new IllegalArgumentException(
                    "El ID del teléfono debe ser mayor a cero");
        }

        Optional<Telefono> telefono =
                telefonoRepository.findById(idTelefono);

        if (telefono.isPresent()) {
            log.info("Teléfono encontrado con ID: {}", idTelefono);
        } else {
            log.warn("No existe un teléfono con ID: {}", idTelefono);
        }

        return telefono;
    }

    // Obtener todos los teléfonos
    public List<Telefono> obtenerTelefonos() {

        log.info("Consultando listado de teléfonos");

        List<Telefono> telefonos = telefonoRepository.findAll();

        log.info("Total de teléfonos encontrados: {}", telefonos.size());

        return telefonos;
    }

    // Actualizar teléfono
    public void actualizarTelefono(Telefono telefono) {

        log.info("Iniciando actualización de teléfono");

        if (telefono == null) {
            throw new IllegalArgumentException(
                    "La información del teléfono es obligatoria");
        }

        if (telefono.getIdTelefono() == null ||
                telefono.getIdTelefono() <= 0) {
            throw new IllegalArgumentException(
                    "El ID del teléfono debe ser mayor a cero");
        }

        if (telefono.getTipoTelefono() == null ||
                telefono.getTipoTelefono().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El tipo de teléfono es obligatorio");
        }

        if (telefono.getTipoTelefono().trim().length() > 30) {
            throw new IllegalArgumentException(
                    "El tipo de teléfono no puede superar los 30 caracteres");
        }

        if (telefono.getLada() <= 0 || telefono.getLada() > 999) {
            throw new IllegalArgumentException(
                    "La lada del teléfono no es válida");
        }

        if (telefono.getNumero() == null ||
                !telefono.getNumero().matches("[0-9]{7,15}")) {
            throw new IllegalArgumentException(
                    "El número debe contener entre 7 y 15 dígitos");
        }

        // Verificar que exista el teléfono
        Optional<Telefono> telefonoExistente =
                telefonoRepository.findById(telefono.getIdTelefono());

        if (telefonoExistente.isEmpty()) {
            log.warn("No existe el teléfono con ID: {}",
                    telefono.getIdTelefono());

            throw new IllegalArgumentException(
                    "El teléfono indicado no existe");
        }

        // Validar usuario relacionado
        if (telefono.getUsuario() == null ||
                telefono.getUsuario().getIdUsuario() == null) {
            throw new IllegalArgumentException(
                    "Debe proporcionar el usuario relacionado");
        }

        Long idUsuario = telefono.getUsuario().getIdUsuario();

        Optional<Usuario> usuarioOptional =
                usuarioRepository.findById(idUsuario);

        if (usuarioOptional.isEmpty()) {
            throw new IllegalArgumentException(
                    "No existe un usuario con el ID indicado: " + idUsuario);
        }

        // Actualizar información del teléfono existente
        Telefono telefonoActual = telefonoExistente.get();

        telefonoActual.setTipoTelefono(
                telefono.getTipoTelefono().trim());

        telefonoActual.setLada(telefono.getLada());
        telefonoActual.setNumero(telefono.getNumero());
        telefonoActual.setUsuario(usuarioOptional.get());

        telefonoRepository.save(telefonoActual);

        log.info("Teléfono actualizado correctamente. ID: {}",
                telefono.getIdTelefono());
    }

    // Eliminar teléfono
    public void eliminarTelefono(Long id) {

        log.info("Iniciando eliminación de teléfono con ID: {}", id);

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del teléfono debe ser mayor a cero");
        }

        // Verificar que exista el teléfono
        Optional<Telefono> telefono = telefonoRepository.findById(id);

        if (telefono.isEmpty()) {
            log.warn("No se puede eliminar. Teléfono inexistente: {}", id);

            throw new IllegalArgumentException(
                    "El teléfono indicado no existe");
        }

        telefonoRepository.delete(telefono.get());

        log.info("Teléfono eliminado correctamente. ID: {}", id);
    }
}