Sistema de Inventario - Spring Boot + JPA

Proyecto desarrollado como parte de la Práctica 63 del curso Profesión Desarrollador Full Stack Java de EBAC.

El objetivo es implementar una aplicación Java utilizando Spring Boot y JPA para administrar productos mediante operaciones CRUD (Create, Read, Update, Delete).

Tecnologías utilizadas

Java 17

Spring Boot 4.2.0

Spring Data JPA

Hibernate

H2 Database

Maven

Lombok

IntelliJ IDEA

Postman

Arquitectura del proyecto

El proyecto utiliza una arquitectura por capas para separar las responsabilidades de la aplicación.

src/main/java/com/ebac/inventario/
│
├── InventarioApplication.java
│
├── entity/
│   └── Producto.java
│
├── repository/
│   └── ProductoRepository.java
│
├── service/
│   └── ProductoService.java
│
└── controller/
└── ProductoController.java

Descripción de las capas

Capa

Responsabilidad

Entity

Representa las entidades relacionadas con las tablas de la base de datos.

Repository

Gestiona el acceso y las operaciones de persistencia mediante JpaRepository.

Service

Contiene la lógica de negocio y las operaciones CRUD.

Controller

Expone los endpoints REST para interactuar con la aplicación.

Base de datos

Se utiliza H2 Database en modo archivo para conservar la información incluso después de detener y reiniciar la aplicación.

Configuración:

Motor: H2 Database.

Base de datos: inventario_db.

Tabla: productos.

Usuario: sa.

Contraseña: vacía (configuración local de práctica).

La base de datos se almacena en la carpeta data/.

Estructura de la tabla productos

Campo

Tipo

id

BIGINT

nombre

VARCHAR(100)

descripcion

VARCHAR(500)

precio

DECIMAL(10,2)

stock

INTEGER

categoria

VARCHAR(80)

Hibernate administra la creación y actualización de la estructura mediante la configuración JPA.

Funcionalidades CRUD

La aplicación permite registrar, consultar, actualizar y eliminar productos.

Método HTTP

Endpoint

Descripción

GET

/api/productos

Obtener todos los productos.

GET

/api/productos/{id}

Obtener un producto por su identificador.

POST

/api/productos

Registrar un nuevo producto.

PUT

/api/productos/{id}

Actualizar un producto existente.

DELETE

/api/productos/{id}

Eliminar un producto.

Ejemplos de peticiones

Registrar producto (POST)

{
"nombre": "Laptop Lenovo",
"descripcion": "Laptop para desarrollo de software",
"precio": 15000.00,
"stock": 10,
"categoria": "Computadoras"
}

Consultar todos los productos (GET)

GET /api/productos

Consultar producto por ID (GET)

GET /api/productos/1

Actualizar producto (PUT)

PUT /api/productos/1

{
"nombre": "Laptop Lenovo ThinkPad",
"descripcion": "Laptop para desarrollo Java",
"precio": 18000.00,
"stock": 15,
"categoria": "Computadoras"
}

Eliminar producto (DELETE)

DELETE /api/productos/1

Configuración y ejecución

Requisitos previos

JDK 17 o superior.

IntelliJ IDEA o cualquier IDE compatible con Java.

Maven (opcional si se utiliza Maven Wrapper).

1. Clonar el repositorio

git clone URL_DE_TU_REPOSITORIO

2. Entrar al proyecto

cd inventario

3. Ejecutar la aplicación

En Windows:

mvnw.cmd spring-boot:run

En Linux o macOS:

./mvnw spring-boot:run

4. Acceder a la aplicación

La API estará disponible localmente en:

http://localhost:8888/api/productos

El puerto corresponde a la configuración local del proyecto y puede modificarse en application.properties.

5. Acceder a H2 Console

http://localhost:8888/h2-console

Datos de conexión:

JDBC URL: jdbc:h2:file:./data/inventario_db
User: sa
Password: (vacío)

Herramientas de prueba

Se utilizó Postman para comprobar los diferentes endpoints y verificar las operaciones CRUD.

También se realizaron consultas directamente en H2 Console para comprobar los registros almacenados.


Autor

Proyecto desarrollado como parte de la formación Profesión Desarrollador Full Stack Java - EBAC.

Repositorio: GitHub

Práctica: Módulo 63 - Spring Boot + JPA