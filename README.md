# Práctica 65 – Microservicios REST con Spring Boot y JPA

## Descripción

Proyecto desarrollado como parte de la Práctica 65 del curso **Profesión Desarrollador Full Stack Java de EBAC**.

El objetivo de esta actividad es fortalecer los conocimientos de Spring Boot, JPA, pruebas unitarias y validaciones para garantizar la integridad de las operaciones realizadas mediante servicios REST.

Se trabajó sobre el proyecto base `ProyectoSpringBootBasico`, utilizando la rama `modulo65` del repositorio de práctica.

## Tecnologías utilizadas

- Java 17.
- Spring Boot.
- Spring Data JPA.
- Spring Web.
- Maven.
- MySQL.
- JUnit 5.
- Mockito.
- Lombok.
- SLF4J / Logback.
- IntelliJ IDEA.

## Repositorio

Repositorio original de la práctica:

https://github.com/spcruzaley/ProyectoSpringBootBasico.git

Repositorio personal:

https://github.com/OmarLara25/ProyectoSpringBootBasico.git

Rama de trabajo:

```bash
modulo65
```

## Objetivos desarrollados

### 1. Corrección de pruebas unitarias

Se trabajó sobre la clase `UsuarioControllerTest`, corrigiendo y complementando los casos de prueba para verificar el comportamiento del controlador.

Se implementaron pruebas para los siguientes escenarios:

| Prueba | Descripción |
|---|---|
| obtenerUsuarios | Consulta de todos los usuarios. |
| obtenerUsuariosCuandoNoExisten | Consulta cuando no hay registros. |
| obtenerUsuarioPorId | Consulta de un usuario existente. |
| obtenerUsuarioPorIdCuandoNoExiste | Consulta de un usuario inexistente. |
| crearUsuario | Registro correcto de un usuario. |
| actualizarUsuario | Actualización de un usuario existente. |
| actualizarUsuarioCuandoElUsuarioNoExiste | Validación de usuario inexistente. |
| eliminarUsuario | Eliminación de un usuario. |
| crearUsuarioCuandoSeaMenorA18 | Validación de edad mínima. |

Se utilizó Mockito para simular las dependencias y comprobar las interacciones entre el controlador y los servicios.

### 2. Implementación de logs

Se incorporaron registros mediante SLF4J y Lombok (`@Slf4j`) para facilitar el seguimiento de las operaciones.

Los registros permiten identificar:

- Ejecución de operaciones.
- Consultas de usuarios.
- Creación y actualización de registros.
- Eliminación de información.
- Situaciones de validación y errores.

También se agregaron logs en los casos de prueba para facilitar el seguimiento de su ejecución.

### 3. Validaciones de usuarios

Se incorporaron validaciones en las operaciones de usuarios para proteger la integridad de la información.

Entre las validaciones implementadas se encuentran:

- Verificar que el objeto recibido no sea nulo.
- Validar que el nombre sea obligatorio.
- Comprobar que el nombre tenga una longitud permitida.
- Validar que la edad sea igual o superior a 18 años.
- Comprobar que el identificador sea válido.
- Verificar que el usuario exista antes de actualizarlo o eliminarlo.

### 4. Validaciones de teléfonos

Se trabajó en las validaciones del servicio de teléfonos para evitar registros inconsistentes.

Entre las reglas consideradas se encuentran:

- Validar que el tipo de teléfono sea obligatorio.
- Verificar la longitud permitida del tipo.
- Validar que la lada tenga dos dígitos.
- Comprobar que el número telefónico contenga entre 7 y 15 dígitos.
- Verificar que el usuario relacionado exista antes de registrar o actualizar un teléfono.

**Regla de integridad referencial:**

No se debe permitir registrar un teléfono asociado a un identificador de usuario que no exista en la base de datos.

## Ejecución del proyecto

### Requisitos previos

Antes de ejecutar el proyecto se requiere:

1. Java JDK 17.
2. Maven.
3. MySQL.
4. IntelliJ IDEA o un IDE compatible con Spring Boot.

### 1. Clonar el repositorio

```bash
git clone -b modulo65 https://github.com/OmarLara25/ProyectoSpringBootBasico.git
```

### 2. Entrar al directorio

```bash
cd ProyectoSpringBootBasico
```

### 3. Configurar la base de datos

Revisar los archivos de configuración disponibles en:

```text
src/main/resources/
```

Configurar la conexión a MySQL de acuerdo con el perfil que se utilizará.

Verificar los siguientes parámetros:

- URL de conexión.
- Nombre de la base de datos.
- Usuario.
- Contraseña.
- Puerto de conexión.

Asegurarse de que MySQL esté iniciado y que la base de datos correspondiente exista.

### 4. Limpiar y compilar

Desde la raíz del proyecto ejecutar:

```bash
mvn clean compile
```

### 5. Ejecutar las pruebas unitarias

Para ejecutar las pruebas del proyecto:

```bash
mvn clean test
```

Maven ejecutará los casos de prueba y mostrará los resultados de cada prueba.

### 6. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

También es posible iniciar la aplicación desde IntelliJ IDEA ejecutando la clase principal de Spring Boot.

## Resultados esperados

Al finalizar la ejecución:

- Las pruebas unitarias deben finalizar correctamente.
- Las operaciones REST deben validar los datos recibidos.
- No se deben permitir referencias a usuarios inexistentes.
- Los logs deben facilitar el seguimiento de las operaciones.
- Las operaciones deben preservar la integridad de la información.

## Estructura general del proyecto

```text
src/
├── main/
│   ├── java/
│   │   └── com/ebac/modulo65/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── repository/
│   │       ├── service/
│   │       └── Modulo65Application.java
│   │
│   └── resources/
│       └── application.properties
│
└── test/
    └── java/
        └── com/ebac/modulo65/
            └── controller/
                └── UsuarioControllerTest.java
```

## Conclusión

Esta práctica permitió reforzar los conocimientos sobre el desarrollo de servicios REST con Spring Boot y JPA, la implementación de pruebas unitarias con JUnit y Mockito, el uso de logs y la aplicación de validaciones para garantizar la integridad de los datos.

**Curso:** Profesión Desarrollador Full Stack Java – EBAC.

**Actividad:** Práctica 65 – Microservicios REST y JPA.

**Autor:** Omar Lara.
