# Módulo 62 - API REST con Spring Boot

## Descripción

Proyecto desarrollado como parte del curso **Profesión Desarrollador
Full Stack Java de EBAC**, correspondiente al módulo 62.

El objetivo es construir una API REST básica utilizando Spring Boot para
realizar operaciones CRUD (Crear, Consultar, Actualizar y Eliminar)
sobre empleados.

Adicionalmente, se implementó un controlador de pruebas
(`pruebaController`) para comprobar el funcionamiento de endpoints GET y
el uso de parámetros dinámicos mediante `@PathVariable`.

La aplicación trabaja con una lista de empleados almacenada en memoria,
sin conexión a una base de datos.

## Tecnologías utilizadas

-   Java 21
-   Spring Boot
-   Maven
-   Spring Web
-   IntelliJ IDEA
-   Postman

## Estructura del proyecto

``` text
src/
└── main/
    ├── java/
    │   └── com/ebac/m62/
    │       ├── controller/
    │       │   ├── EmpleadoController.java
    │       │   └── pruebaController.java
    │       ├── model/
    │       │   └── Empleado.java
    │       └── M62Application.java
    └── resources/
        ├── static/
        ├── templates/
        └── application.properties
```

## Ejecución del proyecto

1.  Clonar el repositorio:

``` bash
git clone https://github.com/OmarLara25/ProyectoSpringBootBasico.git
```

2.  Entrar al directorio del proyecto:

``` bash
cd ProyectoSpringBootBasico
```

3.  Cambiar a la rama del módulo:

``` bash
git checkout modulo62
```

4.  Ejecutar la aplicación desde IntelliJ IDEA, utilizando la clase
    `M62Application`.

También se puede ejecutar desde la terminal.

**Windows:**

``` bash
mvnw.cmd spring-boot:run
```

**Linux / macOS:**

``` bash
./mvnw spring-boot:run
```

La aplicación estará disponible en:

``` text
http://localhost:8080
```

## Controlador de pruebas: pruebaController

Se implementó `pruebaController` como controlador adicional para
realizar pruebas de funcionamiento de la API REST.

Este controlador contiene dos endpoints GET:

### 1. Endpoint de bienvenida

**Método:** GET

``` http
http://localhost:8080/api/hola
```

Respuesta esperada:

``` text
¡Hola! Mi primera API con Spring Boot
```

Este endpoint permite comprobar que el controlador está disponible y
responde correctamente a una petición HTTP GET.

### 2. Endpoint de saludo personalizado

**Método:** GET

``` http
http://localhost:8080/api/saludo/Omar
```

Respuesta esperada:

``` text
¡Hola Omar! Bienvenido a SpringBoot
```

Este endpoint utiliza `@PathVariable` para recibir el nombre
directamente desde la URL y generar una respuesta personalizada.

**Conceptos utilizados:**

-   `@RestController`: identifica la clase como controlador REST.
-   `@RequestMapping("/api")`: establece la ruta base del controlador.
-   `@GetMapping`: define los endpoints que reciben peticiones GET.
-   `@PathVariable`: obtiene el valor enviado como parte de la URL.

## API REST de empleados

Todos los endpoints de empleados utilizan el prefijo `/api`.

  Método   Endpoint                Descripción
  -------- ----------------------- -------------------------------
  GET      `/api/empleados`        Consultar todos los empleados
  GET      `/api/empleados/{id}`   Consultar un empleado por ID
  POST     `/api/empleados`        Registrar un empleado
  PUT      `/api/empleados/{id}`   Actualizar un empleado
  DELETE   `/api/empleados/{id}`   Eliminar un empleado

### Datos iniciales de empleados

Al iniciar la aplicación se cargan tres empleados de ejemplo en una
lista almacenada en memoria:

    ID Nombre         Puesto                 Salario
  ---- -------------- -------------------- ---------
     1 Omar Lara      Desarrollador Java       25000
     2 Carlos Pérez   Analista                 22000
     3 Aaron Ríos     Soporte Técnico          20000

Estos registros permiten realizar las pruebas iniciales de consulta,
actualización y eliminación mediante Postman.

## Pruebas con Postman

La siguiente dirección se utiliza como base para las peticiones:

``` text
http://localhost:8080
```

### 1. Consultar todos los empleados

**Método:** GET

``` http
http://localhost:8080/api/empleados
```

Permite consultar la lista de empleados registrados. Inicialmente deben
aparecer los tres empleados indicados en la sección de datos iniciales.

### 2. Consultar un empleado por ID

**Método:** GET

``` http
http://localhost:8080/api/empleados/1
```

Permite consultar un empleado específico mediante su identificador.

Si el empleado no existe, la API responde con el código HTTP
`404 Not Found`.

### 3. Registrar un empleado

**Método:** POST

``` http
http://localhost:8080/api/empleados
```

En Postman seleccionar **Body → raw → JSON** y enviar:

``` json
{
    "id": 4,
    "nombre": "Juan López",
    "puesto": "Desarrollador Java JR",
    "salario": 28000
}
```

La API recibe los datos mediante `@RequestBody` y agrega el empleado a
la lista en memoria. El identificador se proporciona en el JSON.

### 4. Actualizar un empleado

**Método:** PUT

``` http
http://localhost:8080/api/empleados/4
```

En Postman seleccionar **Body → raw → JSON** y enviar:

``` json
{
    "nombre": "Juan López",
    "puesto": "Desarrollador Java Senior",
    "salario": 35000
}
```

El identificador del empleado se obtiene desde la URL mediante
`@PathVariable`, mientras que los datos que se actualizarán se reciben
mediante `@RequestBody`.

Si el empleado no existe, la API responde con `404 Not Found`.

### 5. Eliminar un empleado

**Método:** DELETE

``` http
http://localhost:8080/api/empleados/4
```

Permite eliminar un empleado de la lista mediante su ID.

-   Si se elimina correctamente y todavía existen empleados, responde
    con `204 No Content`.
-   Si se elimina el último empleado, responde con un mensaje de
    confirmación.
-   Si el ID no existe, responde con `404 Not Found`.
-   Si la lista ya está vacía, responde con `404 Not Found` y un mensaje
    indicando que no existen empleados para eliminar.

## Secuencia sugerida de pruebas

Para comprobar el funcionamiento de las operaciones CRUD en Postman, se
recomienda seguir este orden:

    Orden Método   Petición             Resultado esperado
  ------- -------- -------------------- ----------------------------------------
        1 GET      `/api/empleados`     Consultar los tres empleados iniciales
        2 GET      `/api/empleados/1`   Consultar a Omar Lara
        3 POST     `/api/empleados`     Registrar a Juan López con ID 4
        4 GET      `/api/empleados/4`   Consultar al nuevo empleado
        5 PUT      `/api/empleados/4`   Actualizar sus datos
        6 GET      `/api/empleados/4`   Comprobar los datos actualizados
        7 DELETE   `/api/empleados/4`   Eliminar al empleado
        8 GET      `/api/empleados/4`   Comprobar que responde 404

También se pueden probar identificadores inexistentes para verificar las
respuestas `404 Not Found`.

## Consideraciones

-   Los empleados iniciales y los nuevos registros se almacenan
    temporalmente en una lista de Java.
-   No se utiliza una base de datos.
-   Los registros creados o modificados se pierden al reiniciar la
    aplicación.
-   El ID del empleado se proporciona en el JSON al realizar una
    petición POST.
-   Las operaciones CRUD se realizan mediante los métodos HTTP GET,
    POST, PUT y DELETE.
-   `pruebaController` contiene endpoints adicionales para comprobar el
    funcionamiento de las peticiones GET y el uso de `@PathVariable`.

## Autor

Proyecto académico desarrollado para el módulo 62 del curso **Profesión
Desarrollador Full Stack Java - EBAC**.
