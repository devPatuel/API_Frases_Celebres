# Frases Célebres API

API REST desarrollada con Spring Boot para la gestión de frases célebres, autores y categorías.

## Requisitos

*   **Java**: JDK 17 o superior.
*   **Gradle**: 7.x o superior (se recomienda usar el wrapper `./gradlew` incluido).
*   **Base de Datos**: PostgreSQL.

## Puesta en marcha

1.  **Clonar el repositorio** o descargar el código fuente.
2.  **Configurar la base de datos**:
    *   Asegúrate de tener el servicio de PostgreSQL activo.
    *   Crea una base de datos (por defecto `frases_db` o la que hayas configurado).
    *   Verifica las credenciales en `src/main/resources/application.properties`.
3.  **Ejecutar la aplicación**.

## Usuarios y Roles

La API utiliza **Basic Auth**. Se han preconfigurado los siguientes usuarios para pruebas:

| Username | Password | Rol | Permisos |
| :--- |:---------| :--- | :--- |
| `admin` | `1234`   | **ADMIN** | Acceso total (GET, POST, PUT, DELETE) |
| `user` | `1234`   | **STANDARD** | Solo lectura (GET) |

## Documentación API (Swagger/OpenAPI)

Una vez levantada la aplicación, puedes acceder a la documentación interactiva y probar los endpoints en:

*   **Swagger UI**: `http://localhost:8081/swagger-ui/index.html`
*   **OpenAPI JSON**: `http://localhost:8081/v3/api-docs`

## Ejemplos de llamadas

### 1. Listar todas las frases (Paginado)
![Listar Frases](img.png)

### 2. Obtener la frase del día
![Frase del dia](img_1.png)!Frase del día

### 3. Crear un nuevo Autor (Solo ADMIN)
![Crear autor](img_2.png)!Crear Autor