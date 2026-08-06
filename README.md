# Simulador de Banca en Línea
API REST desarrollada con **Java** y **Spring Boot** que simula las operaciones básicas de un sistema bancario: creación de cuentas, transferencias, retiros, pagos e historial de movimientos, con autenticación segura mediante JWT.

## Tecnologias
- Java 17
- Spring Boot
- Spring Security ,JWT
- Spring Data JPA
- PostgreSQL
- Validaciones
- JWT
- AUTH
## Endpoints
- Creacion de cuenta
- Transferencias
- Historial de movimientos
- Retiro
- Gestion de Pagos
- Inicio de Sesión

## Autenticación
El sistema utiliza JWT para proteger los endpoints. Es necesario iniciar sesión y enviar el token en el header `Authorization: Bearer <token>` para acceder a las rutas protegidas.

## Como ejecutarlo
- Configurar base de datos en application.properties
- Ejecutar con mvn spring-boot:run
- Acceder a Swagger: http://localhost:8080/swagger-ui.html
