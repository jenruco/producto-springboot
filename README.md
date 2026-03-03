# Productos API - Spring Boot

API REST para gestión de productos con autenticación JWT.

---

## Requisitos

- Java 17+
- Maven 3.8+
- PostgreSQL 13+

---

## Configuración de Base de Datos

En el archivo `src/main/resources/application.properties` (o `application.yml`), configurar las siguientes propiedades:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/nombre_bd
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> Ejecutar el script `util.sql` adjunto para crear las tablas y datos iniciales.

---

## Configuración JWT

```properties
app.jwt.secret=tu_clave_secreta_larga
app.jwt.expiration=86400000
```

---

## Ejecución

```bash
mvn spring-boot:run
```

La aplicación correrá por defecto en `http://localhost:8080`.

---

## Endpoints

### Usuarios — `/api/usuarios`

| Método | Ruta                  | Descripción                          | Auth requerida |
|--------|-----------------------|--------------------------------------|----------------|
| GET    | `/api/usuarios`       | Obtiene todos los usuarios           | No             |
| POST   | `/api/usuarios`       | Crea un nuevo usuario                | No             |
| POST   | `/api/usuarios/login` | Autentica usuario y retorna token JWT| No             |

#### Body — Crear usuario (`POST /api/usuarios`)
```json
{
  "nombre": "Juan Pérez",
  "email": "juan@correo.com",
  "password": "123456",
  "rolId": 1
}
```

#### Body — Login (`POST /api/usuarios/login`)
```json
{
  "email": "juan@correo.com",
  "password": "123456"
}
```

#### Respuesta Login
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

### Productos — `/api/productos`

> Todos los endpoints requieren el header `Authorization: Bearer <token>`

| Método | Ruta                   | Descripción                    |
|--------|------------------------|--------------------------------|
| GET    | `/api/productos`       | Lista todos los productos      |
| POST   | `/api/productos`       | Crea un nuevo producto         |
| PUT    | `/api/productos/{id}`  | Edita un producto existente    |
| DELETE | `/api/productos/{id}`  | Elimina un producto (soft delete) |

#### Body — Crear / Editar producto
```json
{
  "nombre": "Laptop",
  "precio": 999.99,
  "stock": 10
}
```

---

## Autenticación

La API utiliza **JWT (JSON Web Token)**. Para acceder a los endpoints protegidos:

1. Obtener el token mediante `POST /api/usuarios/login`
2. Incluir el token en el header de cada solicitud:

```
Authorization: Bearer <token>
```

---

## Colección Postman

Se adjunta la colección de Postman `productos-api.postman_collection.json` con todos los endpoints preconfigurados para facilitar las pruebas de la API.

---

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/jenruco/productos/
│   │   ├── config/          # Configuración de seguridad
│   │   ├── exception/       # Manejo global de excepciones
│   │   ├── producto/        # Módulo de productos
│   │   ├── security/        # Filtros y servicio JWT
│   │   └── usuarios/        # Módulo de usuarios
│   └── resources/
│       └── application.properties
└── test/
```
