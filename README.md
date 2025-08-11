
# Proyecto: Gestión de Usuarios (Spring Boot)

Este proyecto contiene un módulo básico de gestión de usuarios implementado con Spring Boot, JPA (H2) y validación.
El proyecto está pensado para abrirse con **NetBeans** (Maven) o cualquier IDE que soporte Maven y Java 17.

## Requisitos
- JDK 17
- NetBeans 13+ recomendado (o IntelliJ IDEA / Eclipse)
- Maven (NetBeans usa su propio Maven, no es obligatorio tenerlo en PATH)

## Ejecutar en NetBeans
1. Abrir NetBeans -> File -> Open Project -> seleccionar la carpeta `gestion-usuarios-springboot`.
2. Ejecutar el proyecto: botón Run (NetBeans detectará que es un proyecto Maven con Spring Boot).
3. Endpoints:
   - `GET /api/users` — listar usuarios
   - `GET /api/users/{id}` — obtener usuario por id
   - `POST /api/users` — crear usuario (JSON: {"username","email","password"})

## H2 Console
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:gestdb`
- User: `sa` (sin password)
