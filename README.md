# TaskFlow API

Proyecto de clase de Camila Salazar: API REST con Spring Boot 3 y Java 17.

## Swagger

Local: http://localhost:8081/swagger-ui.html

Producción: pendiente de publicar en Render.

## Usuarios de prueba

| Usuario | Contraseña | Rol | Puede |
|---|---|---|---|
| dev | dev123 | DEV | Ver, crear y editar tareas, crear categorías, ver estadísticas |
| admin | admin123 | ADMIN | Todo, incluido eliminar |
| user | user123 | USER | Ver, crear y completar tareas, ver categorías |

Para entrar: en Swagger ejecuta `POST /api/v1/auth/login`, copia el token, pulsa **Authorize** y pégalo (sin la palabra Bearer).

Son claves de demostración. En producción cámbialas con `ADMIN_PASSWORD`, `DEV_PASSWORD` y `USER_PASSWORD`.

## Ejecutar en local

Necesitas Java 17 y MySQL 8 encendido (usuario `root`, clave `rootpassword`, o define `DB_USER` y `DB_PASSWORD`). Abre el proyecto en IntelliJ y ejecuta `TaskFlowApplication`.

## Desplegar (Aiven + Render)

Crea un MySQL gratuito en Aiven y un Web Service en Render con runtime Docker y estas variables:

| Variable | Valor |
|---|---|
| SPRING_PROFILES_ACTIVE | prod |
| SPRING_DB_URL | jdbc:mysql://HOST:PUERTO/defaultdb?sslMode=REQUIRED |
| SPRING_DB_USER | usuario de Aiven |
| SPRING_DB_PASSWORD | clave de Aiven |
| JWT_SECRET | texto aleatorio de 32 caracteres o más |
