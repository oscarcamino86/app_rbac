# Aplicación RBAC (Spring Boot + PostgreSQL)

Esta app implementa RBAC para gestionar usuarios, roles y permisos sobre la tabla `matricula`. Incluye UI simple con Thymeleaf y protección por permisos.

## Requisitos
- Java 17
- Docker + Docker Compose

## Ejecutar con Docker

```powershell
# En la carpeta del proyecto
docker compose up --build
```

La app queda en `http://localhost:8080` y PostgreSQL en `localhost:5432`.

Usuario inicial:
- usuario: `admin`
- contraseña: `admin123`

Roles iniciales:
- `Admin`: permisos `CREATE, READ, UPDATE, DELETE` sobre `matricula`
- `Operador`: permiso `READ` sobre `matricula`

## Ejecutar local (sin Docker)

1. Levanta PostgreSQL (puedes usar docker solo para DB):
```powershell
docker run --name rbacdb -e POSTGRES_USER=rbacuser -e POSTGRES_PASSWORD=rbacpass -e POSTGRES_DB=rbacdb -p 5432:5432 -d postgres:16
```
2. Compila y ejecuta:
```powershell
./mvnw.cmd clean spring-boot:run
```

## Rutas principales
- `/login` formulario de acceso
- `/matriculas` listado y CRUD (según permisos)
- `/admin` panel de administración (solo `Admin`)
  - crear usuarios, crear roles, asignar roles a usuarios
  - editar permisos de roles (checkbox)

## Notas
- Config DB local: `src/main/resources/application.yml`
- En Docker, la app usa las variables `SPRING_DATASOURCE_*` definidas en `docker-compose.yml`.