# Módulo 64 - Sistema de Inventario con Spring Boot, JPA y Mockito


## Descripción

Proyecto desarrollado como parte de las prácticas 63 y 64 del curso **Profesión Desarrollador Full Stack Java de EBAC**.

El objetivo es implementar una aplicación Java utilizando Spring Boot y Spring Data JPA para administrar productos mediante operaciones CRUD (Crear, Consultar, Actualizar y Eliminar).

La aplicación permite gestionar un inventario de productos a través de una API REST y utilizar dos motores de bases de datos:

- **H2:** base de datos persistente en archivos, utilizada como configuración predeterminada.
- **MySQL:** base de datos relacional utilizada como alternativa para almacenar y administrar los registros.

La aplicación permite cambiar entre ambas bases de datos mediante perfiles de configuración de Spring Boot, sin modificar las clases Java ni la lógica de negocio.

Como continuación del proyecto, en el módulo 64 se incorporaron pruebas unitarias utilizando JUnit 5 y Mockito para validar el comportamiento de los métodos del controlador `ProductoController`.

---

## Tecnologías utilizadas

- Java 17
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- Spring Boot Test
- JUnit 5
- Mockito
- H2 Database
- MySQL
- MySQL Connector/J
- Maven
- Lombok
- IntelliJ IDEA
- Postman
- Docker
- Adminer

---

## Estructura del proyecto

```text
inventario/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/ebac/m63/inventario/
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── ProductoController.java
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   └── Producto.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   └── ProductoRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   └── ProductoService.java
│   │   │       │
│   │   │       └── InventarioApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-mysql.properties
│   │
│   └── test/
│       └── java/
│           └── com/ebac/m63/inventario/
│               │
│               ├── InventarioApplicationTests.java
│               │
│               └── controller/
│                   └── ProductoControllerTest.java
│
├── data/
│   └── Base de datos local H2
│
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## Arquitectura de la aplicación

El proyecto utiliza una arquitectura organizada por capas para separar las responsabilidades:

### Entity

**Producto.java**

Representa la entidad que se almacena en la tabla `productos`.

Atributos:

| Campo | Tipo de dato | Descripción |
|---|---|---|
| id | Long | Identificador del producto |
| nombre | String | Nombre del producto |
| descripcion | String | Descripción del producto |
| precio | BigDecimal | Precio del producto |
| stock | Integer | Cantidad disponible |
| categoria | String | Categoría del producto |

### Repository

**ProductoRepository.java**

Interfaz que extiende de `JpaRepository<Producto, Long>`.

Permite utilizar los métodos de persistencia proporcionados por Spring Data JPA para realizar operaciones CRUD sin necesidad de implementar manualmente las consultas SQL básicas.

### Service

**ProductoService.java**

Contiene la lógica de negocio y utiliza el repositorio para ejecutar las operaciones de consulta, registro, actualización y eliminación de productos.

### Controller

**ProductoController.java**

Expone los endpoints REST para permitir que los clientes interactúen con el inventario mediante solicitudes HTTP.

---

## Funcionalidades CRUD

La API permite realizar las siguientes operaciones:

| Método HTTP | Endpoint | Descripción |
|---|---|---|
| GET | `/api/productos` | Consultar todos los productos |
| GET | `/api/productos/{id}` | Consultar un producto por ID |
| POST | `/api/productos` | Registrar un producto |
| PUT | `/api/productos/{id}` | Actualizar un producto |
| DELETE | `/api/productos/{id}` | Eliminar un producto |

---

## Configuración de las bases de datos

La aplicación permite trabajar con dos motores de bases de datos mediante perfiles de Spring Boot.

### 1. H2 Database

H2 es la base de datos configurada de manera predeterminada.

Se utiliza una base de datos persistente almacenada en archivos dentro del directorio `data`, evitando perder los registros al detener la aplicación.

Archivo de configuración:

`src/main/resources/application.properties`

```properties
spring.application.name=inventario

# Configuración de H2 - Base de datos persistente
spring.datasource.url=jdbc:h2:file:./data/inventario_db;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# Configuración JPA / Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update

# Mostrar consultas SQL
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Consola H2
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Puerto del servidor
server.port=8888
```

**Acceso a la consola H2:**

`http://localhost:8888/h2-console`

Datos de conexión:

| Parámetro | Valor |
|---|---|
| JDBC URL | `jdbc:h2:file:./data/inventario_db` |
| User Name | `sa` |
| Password | Vacío |
| Driver Class | `org.h2.Driver` |

**Iniciar la aplicación con H2:**

Desde IntelliJ IDEA, ejecutar la clase `InventarioApplication` sin activar ningún perfil adicional.

También se puede iniciar desde la terminal:

```bash
.\mvnw.cmd spring-boot:run
```

### 2. MySQL

MySQL se utiliza como una segunda alternativa para almacenar y consultar los productos.

La conexión se administra mediante un archivo independiente de configuración.

Archivo:

`src/main/resources/application-mysql.properties`

```properties
spring.application.name=inventario

# Configuración MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/modulo63?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD

# Hibernate / JPA
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update

# Consultas SQL
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8888
```

**Importante:** sustituir `TU_PASSWORD` por la contraseña configurada para el usuario MySQL.

#### Crear la base de datos

Antes de iniciar la aplicación, crear la base de datos en MySQL:

```sql
CREATE DATABASE modulo63
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

La administración de MySQL se realiza mediante Adminer.

Acceso:

`http://localhost:8080`

La aplicación utiliza la conexión local de MySQL mediante el puerto `3306`.

#### Activar el perfil MySQL

Para utilizar MySQL es necesario activar el perfil `mysql` de Spring Boot.

**Desde IntelliJ IDEA:**

1. Abrir Run → Edit Configurations.
2. Seleccionar `InventarioApplication`.
3. Localizar el campo Active profiles.
4. Escribir `mysql`.
5. Guardar los cambios con Apply y OK.
6. Ejecutar la aplicación.

**Desde la terminal:**

```bash
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

Con este perfil Spring Boot utiliza `application-mysql.properties` en lugar de la configuración predeterminada de H2.

### 3. Cambiar entre H2 y MySQL

| Característica | H2 | MySQL |
|---|---|---|
| Archivo de configuración | `application.properties` | `application-mysql.properties` |
| Perfil | Predeterminado | `mysql` |
| Base de datos | `inventario_db` | `modulo63` |
| Puerto de aplicación | 8888 | 8888 |
| Administración | Consola H2 | Adminer |
| Persistencia | Archivo local | Servidor MySQL |

**Para utilizar H2:** ejecutar la aplicación sin activar perfiles.

**Para utilizar MySQL:** activar el perfil `mysql`.

Ambas configuraciones utilizan las mismas entidades, repositorios, servicios y controladores. Spring Data JPA y Hibernate se encargan de interactuar con el motor de base de datos seleccionado.

---

## Ejecución del proyecto

### Requisitos previos

- Java 17 o superior compatible con el proyecto.
- Maven.
- IntelliJ IDEA.
- Docker, si se utiliza MySQL mediante contenedores.
- MySQL y Adminer, para las pruebas con este motor.

### Iniciar el proyecto

1. Clonar el repositorio:

```bash
git clone https://github.com/OmarLara25/ProyectoSpringBootBasico.git
```

2. Entrar al directorio:

```bash
cd ProyectoSpringBootBasico
```

3. Cambiar a la rama correspondiente:

```bash
git checkout modulo64
```

4. Abrir el proyecto en IntelliJ IDEA.

5. Cargar las dependencias Maven.

6. Configurar la base de datos que se desea utilizar.

7. Ejecutar `InventarioApplication.java`.

---

## Pruebas con Postman

La API REST se encuentra disponible en:

`http://localhost:8888`

### Consultar todos los productos

```http
GET http://localhost:8888/api/productos
```

### Consultar un producto por ID

```http
GET http://localhost:8888/api/productos/1
```

### Registrar un producto

```http
POST http://localhost:8888/api/productos
Content-Type: application/json
```

```json
{
    "nombre": "Laptop Lenovo",
    "descripcion": "Laptop para desarrollo Java",
    "precio": 15000.00,
    "stock": 5,
    "categoria": "Computadoras"
}
```

### Actualizar un producto

```http
PUT http://localhost:8888/api/productos/1
Content-Type: application/json
```

```json
{
    "nombre": "Laptop Lenovo ThinkPad",
    "descripcion": "Laptop actualizada para desarrollo",
    "precio": 16500.00,
    "stock": 8,
    "categoria": "Computadoras"
}
```

### Eliminar un producto

```http
DELETE http://localhost:8888/api/productos/1
```

---

# Pruebas unitarias con JUnit 5 y Mockito (Módulo 64)

## Descripción

Como continuación de la práctica del módulo 63, se implementaron pruebas unitarias para validar el comportamiento de los métodos del controlador `ProductoController`.

El objetivo de esta actividad es comprobar que las operaciones CRUD funcionan correctamente, aislando el controlador de la capa de servicios mediante objetos simulados (*Mocks*).

Las pruebas permiten verificar las respuestas HTTP, los datos devueltos y las interacciones entre el controlador y el servicio.

## Tecnologías utilizadas

- JUnit 5: Framework para la ejecución y organización de pruebas unitarias.
- Mockito: Biblioteca para crear objetos simulados y verificar interacciones entre componentes.
- MockitoExtension: Integración de Mockito con JUnit 5.
- Spring Boot Test: Herramientas para realizar pruebas dentro del ecosistema Spring Boot.
- Maven: Administración de dependencias y ejecución automatizada de pruebas.

## Estructura de las pruebas

La clase de pruebas se encuentra en:

`src/test/java/com/ebac/m63/inventario/controller/ProductoControllerTest.java`

También se conserva la prueba de inicialización del contexto de Spring Boot:

`src/test/java/com/ebac/m63/inventario/InventarioApplicationTests.java`

## Configuración de Mockito

Para realizar las pruebas se utilizaron las siguientes anotaciones:

| Anotación | Descripción |
|---|---|
| `@ExtendWith(MockitoExtension.class)` | Integra Mockito con JUnit 5. |
| `@Mock` | Crea un objeto simulado de ProductoService. |
| `@InjectMocks` | Inyecta el objeto simulado en ProductoController. |
| `@Test` | Identifica los métodos que se ejecutarán como pruebas. |

La implementación permite probar el controlador sin depender directamente de las operaciones reales de la capa de servicios.

### 1. when().thenReturn()

Permite definir el comportamiento esperado de un método simulado y establecer el resultado que debe devolver.

Ejemplo:

```java
when(productoService.obtenerPorId(1L))
    .thenReturn(Optional.of(producto));
```

Cuando se solicita un producto con identificador 1, Mockito devuelve el producto previamente preparado para la prueba.

### 2. verify(mock, times(numero))

Permite verificar que un método del objeto simulado haya sido invocado un número determinado de veces.

Ejemplo:

```java
verify(productoService, times(1))
    .obtenerPorId(1L);
```

Con esto se comprueba que el controlador realizó exactamente una llamada al servicio para consultar el producto.

### 3. doNothing().when(mock)

Se utiliza para simular métodos que no devuelven ningún resultado (`void`).

Ejemplo:

```java
doNothing().when(productoService)
    .eliminarProducto(1L);
```

Permite simular la eliminación de un producto sin ejecutar la operación real del servicio.

## Casos de prueba implementados

Se desarrollaron cinco métodos de prueba correspondientes a las operaciones CRUD del controlador:

| Método de prueba | Operación validada | Resultado esperado |
|---|---|---|
| `obtenerPorId()` | Consulta por identificador | HTTP 200 OK |
| `obtenerTodos()` | Consulta de productos | HTTP 200 OK |
| `guardarProducto()` | Registro de producto | HTTP 201 CREATED |
| `actualizarProducto()` | Actualización de producto | HTTP 200 OK |
| `eliminarProducto()` | Eliminación de producto | HTTP 200 OK |

Cada prueba utiliza datos simulados para comprobar la respuesta del controlador y verificar las interacciones con `ProductoService`.

## Organización de las pruebas

Se utilizó el patrón Arrange, Act, Assert (AAA), que permite organizar cada prueba en tres etapas:

1. **Arrange:** preparación de los datos y configuración del comportamiento de los mocks.
2. **Act:** ejecución del método que se desea probar.
3. **Assert:** validación del resultado obtenido y verificación de las interacciones realizadas.

Esta organización facilita la lectura, mantenimiento y comprensión de las pruebas unitarias.

## Ejecución de las pruebas con Maven

Para ejecutar las pruebas desde la terminal, es necesario ubicarse en el directorio raíz del proyecto, donde se encuentra el archivo `pom.xml`.

Ejecutar:

```bash
mvn clean test
```

También se puede utilizar Maven Wrapper:

```powershell
.\mvnw.cmd clean test
```

Maven compila el proyecto, ejecuta las pruebas detectadas por JUnit y muestra el resultado general de la ejecución.

## Resultados de las pruebas

Se ejecutaron satisfactoriamente las cinco pruebas unitarias de `ProductoControllerTest` y una prueba de contexto de Spring Boot (`InventarioApplicationTests`).

**Resultado de ejecución:**

| Clase de prueba | Pruebas ejecutadas | Errores |
|---|---:|---:|
| ProductoControllerTest | 5 | 0 |
| InventarioApplicationTests | 1 | 0 |
| **Total** | **6** | **0** |

Resultado final de Maven:

```text
Tests run: 6, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

La ejecución confirmó que los cinco métodos del controlador cumplen con los comportamientos esperados y que el contexto de Spring Boot puede inicializarse correctamente.

## Objetivos de aprendizaje del módulo 64

Durante esta práctica se trabajó con:

- Fundamentos de pruebas unitarias en Java.
- Integración de JUnit 5 con Spring Boot.
- Uso de Mockito para simular dependencias.
- Implementación de `@Mock` e `@InjectMocks`.
- Configuración de comportamientos mediante `when().thenReturn()`.
- Verificación de interacciones mediante `verify()` y `times()`.
- Simulación de métodos `void` mediante `doNothing().when()`.
- Organización de pruebas utilizando Arrange, Act y Assert.
- Ejecución automatizada de pruebas mediante Maven.
- Validación de los resultados de las pruebas unitarias.

---

## Objetivos de aprendizaje

Durante el desarrollo de estas prácticas se trabajó con:

- Implementación de entidades mediante JPA.
- Mapeo de clases Java hacia tablas relacionales.
- Uso de Spring Data JPA y JpaRepository.
- Implementación de operaciones CRUD.
- Separación de responsabilidades mediante Controller, Service, Repository y Entity.
- Configuración de Hibernate.
- Persistencia de información con H2.
- Conexión y administración de MySQL.
- Uso de perfiles de Spring Boot para alternar motores de bases de datos.
- Pruebas de endpoints REST utilizando Postman.
- Implementación de pruebas unitarias con JUnit 5 y Mockito.
- Simulación y verificación de dependencias mediante mocks.
- Ejecución de pruebas automatizadas con Maven.

---

## Historial de prácticas

| Módulo | Actividad | Estado |
|---|---|---|
| 63 | Sistema de Inventario con Spring Boot y JPA | Completado |
| 64 | Pruebas unitarias con JUnit 5 y Mockito | Completado |

---

## Autor

Proyecto desarrollado como parte del curso **Profesión Desarrollador Full Stack Java de EBAC**.

**Módulo 63:** Sistema de Inventario con Spring Boot y JPA.

**Módulo 64:** Pruebas unitarias con JUnit 5 y Mockito.

**Repositorio:** https://github.com/OmarLara25/ProyectoSpringBootBasico

**Rama de trabajo:** `modulo64`
