# Proyecto de Sistema SaaS con arquitectura multi-tenant para bibliotecas

## Integrantes (Grupo 1)
- Deyvis Eliezer García Ruiz
- Enzo Gabriel Caballero Crisostomo
- Juan Sebastian Quevedo Briceño
- Keira Stephanie Palomino Requiz
- Johan Ayato Seancas Barreto

## Lenguaje de programación
Java

## Framework
Spring Boot

## Base de datos
MySQL

# Problemática principal
En la actualidad, muchas librerías cuentan con limitaciones tecnológicas para gestionar su catálogo. En esta situación, se logran identificar tres ejes críticos que impactan en la supervisión y toma de decisiones:
## Inestabilidad e inconsistencia en la persistencia de datos
La carencia de un SGBD robusto ocasiona problemas de redundancia de datos, pérdidas de integridad y desactualización en los registros de catálogo.
## Deficiencia en la organización estructural y supervisión del stock
Esto impide un seguimiento en tiempo real del stock disponible, generando asimetrías de información que afectan principalmente la auditoría interna y los procesos de fiscalización y reabastecimiento.
## Vulnerabilidad en la seguridad y ausencia de entornos privados
La falta de seguridad y privacidad en los datos almacenados aumenta el riesgo de accesos no autorizados, alteración de la información y filtración de activos digitales.

Ante este escenario, se determina la necesidad imperativa de diseñar e implementar un sistema de gestión centralizado que aloje la totalidad de la información bibliográfica y el stock disponible dentro de un repositorio privado, seguro y de alta disponibilidad.

# Instalación
1. Instalar MySQL Workbench.
2. Una vez instalado, crear un nuevo servidor, de nombre localhost y una contraseña propia.
3. Realizar la consulta de creación de base de datos:
```sql
CREATE DATABASE bd_saas_libros;
USE bd_saas_libros;
```
4. Clonar el repositorio de GitHub, desde el último branch (feature/version10).
```bash
git clone -b feature/version10 --single-branch https://github.com/EnzoCaballero156/proyecto-epd-java-saas-grupo1.git
```
5. Entrar a la carpeta creada e ingresar a `src/main/resources`.
6. Editar el archivo `application.yaml`: 
- En username, poner root (el nombre de usuario por defecto).
- En password, se ingresa la contraseña del servidor creado en MySQL. 
- El archivo debe quedar de esta forma:
```yaml
application:
  security:
    jwt:
      secret-key: ${JWT_SECRET_KEY}
      expiration: 3600000
      
spring:
  application:
    name: saas-libros
  datasource:
    url: jdbc:mysql://localhost:3306/bd_saas_libros
    username: root
    password: (contraseña)
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```
6. Ingresar a `src/main/java/com/pe/idat/saas_libros/saas_libros`.
7. Ejecutar `SaasLibrosApplication.java` para activar el servidor y realizar las pruebas en Postman.

# Ejemplos de petición
## Registro de usuario
**Método:** POST

**Ruta:** http://localhost:8080/auth/register

**Cuerpo:**
```json
{
  "nombreUsuario": "Adrián Pérez",
  "telefonoUsuario": "912345678",
  "dni": "01234567",
  "nombreBiblioteca": "Biblioteca 1",
  "razonSocial": "Biblioteca 1 S.A.C.",
  "telefonoBiblioteca": "987654321",
  "paisID": 24,
  "departamento": "Lima",
  "distrito": "Villa María del Triunfo",
  "referencias": "Calle 2",
  "email": "biblioteca1@gmail.com",
  "contrasenia": "123456abcdef"
}
```

**RESPUESTA:**
```json
{
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6..."
}
```

## Registrar libro
**Método:** POST

**Ruta:** http://localhost:8080/inventario/registrar-libro

**Headers:** Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6...

**Cuerpo:**
```json
{
  "autorID": 7,
  "titulo": "Don Quijote de la Mancha",
  "generos": [3, 6],
  "anio": "1605",
  "precio": 70.50,
  "stock": 120
}
```

**RESPUESTA:**
```json
{
    "titulo": "Don Quijote de la Mancha",
    "anio": "1605",
    "generos": ["Novela", "Entretenimiento"],
    "autor": "Miguel de Cervantes",
    "precio": 70.5,
    "stock": 120
}
```