# API de inventario de productos

Proyecto de Diego Agüero. API REST desarrollada con Spring Boot, Spring Data JPA y MySQL para crear, consultar, actualizar y eliminar productos.

## Requisitos

- JDK 17 o superior.
- Maven 3.6.3 o superior.
- MySQL 8 en ejecución.

## Configurar y ejecutar

1. Crea la base de datos (o deja que MySQL la cree para el usuario configurado):

   ```sql
   CREATE DATABASE inventario;
   ```

2. Configura las variables de entorno para tu conexión. Por defecto se usa `localhost:3306`, el usuario `root` y contraseña vacía. En PowerShell, por ejemplo:

   ```powershell
   $env:DB_URL="jdbc:mysql://localhost:3306/inventario?useSSL=false&serverTimezone=UTC"
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="tu_clave"
   ```

3. Desde la carpeta `demo`, compila y ejecuta:

   ```bash
   mvn spring-boot:run
   ```

   La API queda disponible en `http://localhost:8080`.

La entidad y la tabla `productos` se sincronizan mediante JPA/Hibernate (`ddl-auto=update`). Para otro entorno, define `DB_URL`, `DB_USERNAME` y `DB_PASSWORD`; no guardes credenciales reales en el repositorio.

## Endpoints

Todos los endpoints usan la ruta base `/api/productos` y reciben/devuelven JSON.

| Método | Ruta | Descripción | Respuesta correcta |
| --- | --- | --- | --- |
| GET | `/api/productos` | Lista los productos | `200 OK` |
| GET | `/api/productos/{id}` | Obtiene un producto | `200 OK`; `404 Not Found` si no existe |
| POST | `/api/productos` | Crea un producto | `201 Created`; `400 Bad Request` si los datos no son válidos |
| PUT | `/api/productos/{id}` | Reemplaza nombre, precio y stock | `200 OK`; `400` por datos inválidos; `404` si no existe |
| DELETE | `/api/productos/{id}` | Elimina un producto | `200 OK`; `404 Not Found` si no existe |

Ejemplo de cuerpo para crear o actualizar (el ID lo asigna la base de datos):

```json
{
  "nombre": "Teclado",
  "precio": 24999.90,
  "stock": 15
}
```

El nombre es obligatorio y admite hasta 100 caracteres; el precio debe ser no negativo y admite hasta dos decimales; el stock debe ser un entero no negativo. Los errores se devuelven en JSON con estado, mensaje, ruta y, cuando aplica, el detalle de los campos inválidos.
