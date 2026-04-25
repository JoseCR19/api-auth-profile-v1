# api-auth-profile-v1

Microservicio de autenticación y perfil de usuario para el sistema de citas de fisioterapia.

## Descripción

Este servicio se encarga de registrar usuarios, autenticar credenciales, generar tokens JWT y exponer el perfil autenticado.

Forma parte de una arquitectura de microservicios y será consumido por otros servicios, como el servicio de citas, para validar usuarios.

## Tecnologías

- Java 21
- Quarkus
- Maven
- PostgreSQL
- Hibernate ORM with Panache
- SmallRye JWT
- BCrypt
- OpenAPI / Swagger

## Endpoints

### Registro

POST /auth/register

Body:
{
  "documentNumber": "70584920",
  "fullName": "Jose Amadeo Castillo Romero",
  "email": "jcasrome@gmail.com",
  "password": "123456"
}

### Login

POST /auth/login

Body:
{
  "documentNumber": "70584920",
  "password": "123456"
}

Response:
{
  "accessToken": "jwt-token",
  "tokenType": "Bearer",
  "expiresIn": 3600
}

### Perfil autenticado

GET /auth/profile

Header:
Authorization: Bearer <token>

## Ejecución local

./mvnw quarkus:dev

Swagger:
http://localhost:8081/q/swagger-ui

## Tests

./mvnw test

## Seguridad

Las contraseñas se almacenan encriptadas con BCrypt.

El token JWT se genera durante el login, se firma con una llave privada y se valida con una llave pública.

## Nota de seguridad

Las llaves JWT incluidas en `src/main/resources/keys` son únicamente para ejecución local y fines académicos. En un entorno productivo, la llave privada no debe versionarse y debe gestionarse mediante un secret manager o variables seguras.