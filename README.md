# TaskFlow API

Proyecto de clase de Camila Salazar: API REST con Spring Boot 3 y Java 17.

## Swagger

http://localhost:8081/swagger-ui.html

## Usuarios de prueba

| Usuario | Contraseña | Rol | Puede |
|---|---|---|---|
| dev | dev123 | DEV | Ver, crear y editar tareas, crear categorías, ver estadísticas |
| admin | admin123 | ADMIN | Todo, incluido eliminar |
| user | user123 | USER | Ver, crear y completar tareas, ver categorías |

Para entrar: en Swagger ejecuta `POST /api/v1/auth/login`, copia el token, pulsa **Authorize** y pégalo (sin la palabra Bearer).
