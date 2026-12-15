package com.ebac.modulo65.controller;

import com.ebac.modulo65.dto.Usuario;
import com.ebac.modulo65.service.UsuarioService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Slf4j
@ExtendWith(MockitoExtension.class)
class UsuarioControllerTest {

    @Mock
    UsuarioService usuarioService;

    @InjectMocks
    UsuarioController usuarioController;

    // Obtener todos los usuarios
    @Test
    void obtenerUsuarios() {

        int usuarios = 5;
        List<Usuario> usuariosListExpected = crearUsuarios(usuarios);

        // Configuramos el comportamiento del mock
        when(usuarioService.obtenerUsuarios())
                .thenReturn(usuariosListExpected);

        // Ejecutamos el método del controlador
        ResponseWrapper<List<Usuario>> response =
                usuarioController.obtenerUsuarios();

        List<Usuario> usuariosListActual =
                response.getResponseEntity().getBody();

        // Imprimimos los usuarios en el LOG
        log.info("===== LISTA DE USUARIOS =====");

        usuariosListActual.forEach(usuario ->
                log.info("ID: {} | Nombre: {} | Edad: {}",
                        usuario.getIdUsuario(),
                        usuario.getNombre(),
                        usuario.getEdad())
        );

        log.info("=============================");

        // Validamos el resultado
        assertTrue(response.isSuccess());
        assertEquals(200,
                response.getResponseEntity().getStatusCode().value());

        assertNotNull(usuariosListActual);
        assertEquals(usuarios, usuariosListActual.size());
        assertEquals(usuariosListExpected, usuariosListActual);

        verify(usuarioService, times(1)).obtenerUsuarios();
    }

    // Obtener usuarios cuando no existen
    @Test
    void obtenerUsuariosCuandoNoExisten() {

        // Configuramos el comportamiento del mock
        when(usuarioService.obtenerUsuarios())
                .thenReturn(List.of());

        // Ejecutamos el método del controlador
        ResponseWrapper<List<Usuario>> response =
                usuarioController.obtenerUsuarios();

        List<Usuario> usuarioListActual =
                response.getResponseEntity().getBody();

        log.info("===== PRUEBA: OBTENER USUARIOS VACÍOS =====");
        log.info("Cantidad de usuarios obtenidos: {}",
                usuarioListActual.size());
        log.info("¿La lista está vacía?: {}",
                usuarioListActual.isEmpty());

        // Validamos el resultado
        assertTrue(response.isSuccess());
        assertNotNull(usuarioListActual);
        assertTrue(usuarioListActual.isEmpty());

        verify(usuarioService, times(1)).obtenerUsuarios();
    }

    // Obtener usuario por ID
    @Test
    void obtenerUsuarioPorId() {

        Long idUsuario = 1L;
        Optional<Usuario> usuarioExpected =
                Optional.of(crearUsuarios(1).get(0));

        // Configuramos el comportamiento del mock
        when(usuarioService.obtenerUsuarioPorId(idUsuario))
                .thenReturn(usuarioExpected);

        // Ejecutamos el método del controlador
        ResponseWrapper<Usuario> response =
                usuarioController.obtenerUsuarioPorId(idUsuario);

        Usuario usuarioActual =
                response.getResponseEntity().getBody();

        log.info("===== PRUEBA: OBTENER USUARIO POR ID =====");
        log.info("ID solicitado: {}", idUsuario);
        log.info("Usuario encontrado: {}", usuarioActual.getNombre());
        log.info("Edad: {}", usuarioActual.getEdad());

        // Validamos el resultado
        assertTrue(response.isSuccess());
        assertEquals(200,
                response.getResponseEntity().getStatusCode().value());

        assertNotNull(usuarioActual);
        assertEquals("Nombre1", usuarioActual.getNombre());

        verify(usuarioService, times(1))
                .obtenerUsuarioPorId(idUsuario);
    }

    // Obtener usuario cuando no existe
    @Test
    void obtenerUsuarioPorIdCuandoNoExiste() {

        Long idUsuario = 1L;

        // Configuramos el comportamiento del mock
        when(usuarioService.obtenerUsuarioPorId(idUsuario))
                .thenReturn(Optional.empty());

        // Ejecutamos el método del controlador
        ResponseWrapper<Usuario> response =
                usuarioController.obtenerUsuarioPorId(idUsuario);

        Usuario usuarioActual =
                response.getResponseEntity().getBody();

        log.info("===== PRUEBA: USUARIO NO ENCONTRADO =====");
        log.info("ID solicitado: {}", idUsuario);
        log.info("Usuario encontrado: {}", usuarioActual != null);
        log.info("Código de respuesta: {}",
                response.getResponseEntity().getStatusCode().value());

        // Validamos el resultado
        assertFalse(response.isSuccess());
        assertEquals(404,
                response.getResponseEntity().getStatusCode().value());

        assertNull(usuarioActual);

        verify(usuarioService, times(1))
                .obtenerUsuarioPorId(idUsuario);
    }

    // Crear usuario
    @Test
    void crearUsuario() throws Exception {

        Usuario usuarioExpected = crearUsuarios(1).get(0);

        // Configuramos el comportamiento del mock
        when(usuarioService.crearUsuario(usuarioExpected))
                .thenReturn(usuarioExpected);

        // Ejecutamos el método del controlador
        ResponseWrapper<Usuario> response =
                usuarioController.crearUsuario(usuarioExpected);

        Usuario usuarioActual =
                response.getResponseEntity().getBody();

        log.info("===== PRUEBA: CREAR USUARIO =====");
        log.info("Nombre del usuario: {}", usuarioActual.getNombre());
        log.info("Edad: {}", usuarioActual.getEdad());
        log.info("Código de respuesta: {}",
                response.getResponseEntity().getStatusCode().value());

        // Validamos el resultado
        assertTrue(response.isSuccess());
        assertEquals(201,
                response.getResponseEntity().getStatusCode().value());

        assertNotNull(usuarioActual);
        assertEquals(usuarioExpected.getNombre(),
                usuarioActual.getNombre());

        verify(usuarioService, times(1))
                .crearUsuario(usuarioExpected);
    }

    // Actualizar usuario
    @Test
    void actualizarUsuario() {

        Long idUsuario = 5L;
        String nombreActualizado = "Beatriz";
        int edadActualizada = 25;

        Usuario usuarioAntiguo = new Usuario();
        usuarioAntiguo.setIdUsuario(idUsuario);
        usuarioAntiguo.setNombre("Julieta");
        usuarioAntiguo.setEdad(28);

        Usuario usuarioActualizado = new Usuario();
        usuarioActualizado.setNombre(nombreActualizado);
        usuarioActualizado.setEdad(edadActualizada);

        // Configuramos el comportamiento del mock
        when(usuarioService.obtenerUsuarioPorId(idUsuario))
                .thenReturn(Optional.of(usuarioAntiguo));

        // Ejecutamos el método del controlador
        ResponseWrapper<Usuario> response =
                usuarioController.actualizarUsuario(
                        idUsuario, usuarioActualizado);

        Usuario usuarioActual =
                response.getResponseEntity().getBody();

        log.info("===== PRUEBA: ACTUALIZAR USUARIO =====");
        log.info("ID del usuario: {}", usuarioActual.getIdUsuario());
        log.info("Nombre anterior: {}", usuarioAntiguo.getNombre());
        log.info("Nombre actualizado: {}", usuarioActual.getNombre());
        log.info("Edad actualizada: {}", usuarioActual.getEdad());

        // Validamos el resultado
        assertTrue(response.isSuccess());
        assertEquals(200,
                response.getResponseEntity().getStatusCode().value());

        assertNotNull(usuarioActual);
        assertEquals(idUsuario, usuarioActual.getIdUsuario());
        assertEquals(nombreActualizado, usuarioActual.getNombre());
        assertEquals(edadActualizada, usuarioActual.getEdad());

        verify(usuarioService, times(1))
                .obtenerUsuarioPorId(idUsuario);

        verify(usuarioService, times(1))
                .actualizarUsuario(usuarioActualizado);
    }

    // Actualizar usuario cuando no existe
    @Test
    void actualizarUsuarioCuandoElUsuarioNoExiste() {

        Long idUsuario = 5L;

        Usuario usuarioActualizado = new Usuario();
        usuarioActualizado.setNombre("Beatriz");
        usuarioActualizado.setEdad(25);

        // Configuramos el comportamiento del mock
        when(usuarioService.obtenerUsuarioPorId(idUsuario))
                .thenReturn(Optional.empty());

        // Ejecutamos el método del controlador
        ResponseWrapper<Usuario> response =
                usuarioController.actualizarUsuario(
                        idUsuario, usuarioActualizado);

        Usuario usuarioActual =
                response.getResponseEntity().getBody();

        log.info("===== PRUEBA: ACTUALIZAR USUARIO INEXISTENTE =====");
        log.info("ID solicitado: {}", idUsuario);
        log.info("¿Se encontró el usuario?: {}", usuarioActual != null);
        log.info("Código de respuesta: {}",
                response.getResponseEntity().getStatusCode().value());

        // Validamos el resultado
        assertFalse(response.isSuccess());
        assertEquals(404,
                response.getResponseEntity().getStatusCode().value());

        assertNull(usuarioActual);

        verify(usuarioService, never())
                .actualizarUsuario(usuarioActualizado);
    }

    // Eliminar usuario
    @Test
    void eliminarUsuario() {

        Long idUsuario = 1L;

        // Ejecutamos el método del controlador
        ResponseWrapper<Void> response =
                usuarioController.eliminarUsuario(idUsuario);

        log.info("===== PRUEBA: ELIMINAR USUARIO =====");
        log.info("ID del usuario eliminado: {}", idUsuario);
        log.info("Operación exitosa: {}", response.isSuccess());
        log.info("Código de respuesta: {}",
                response.getResponseEntity().getStatusCode().value());

        // Validamos el resultado
        assertTrue(response.isSuccess());
        assertEquals(204,
                response.getResponseEntity().getStatusCode().value());

        verify(usuarioService, times(1))
                .eliminarUsuario(idUsuario);
    }

    // Crear usuario menor de 18 años
    @Test
    void crearUsuarioCuandoSeaMenorA18() throws Exception {

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(1L);
        usuario.setNombre("Nombre");
        usuario.setEdad(10);

        // Configuramos el comportamiento del mock
        doThrow(new Exception(
                "No se permiten usuarios menores de 18 años"))
                .when(usuarioService).crearUsuario(usuario);

        // Ejecutamos el método del controlador
        ResponseWrapper<Usuario> response =
                usuarioController.crearUsuario(usuario);

        Usuario usuarioActual =
                response.getResponseEntity().getBody();


        log.info("===== PRUEBA: VALIDACIÓN DE EDAD =====");
        log.info("Nombre: {}", usuario.getNombre());
        log.info("Edad proporcionada: {}", usuario.getEdad());
        log.info("¿Se creó el usuario?: {}", usuarioActual != null);
        log.info("Código de respuesta: {}",
                response.getResponseEntity().getStatusCode().value());

        // Validamos el resultado
        assertFalse(response.isSuccess());
        assertEquals(400,
                response.getResponseEntity().getStatusCode().value());

        assertNull(usuarioActual);

        verify(usuarioService, times(1))
                .crearUsuario(usuario);
    }

    // Método auxiliar para generar usuarios de prueba
    private List<Usuario> crearUsuarios(int elementos) {

        return IntStream.range(1, elementos + 1)
                .mapToObj(i -> {

                    Usuario usuario = new Usuario();

                    usuario.setIdUsuario((long) i);
                    usuario.setNombre("Nombre" + i);
                    usuario.setEdad(15 + i);

                    return usuario;

                }).collect(Collectors.toList());
    }
}