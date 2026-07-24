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
```bash
CREATE DATABASE bd_saas_libros
USE bd_saas_libros
```
4. De ahí, se debe editar el archivo application.yaml. 
En username, poner root (el nombre de usuario por defecto).
En password, se ingresa la contraseña del servidor creado en MySQL. 
El archivo debe quedar de esta manera:
```bash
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
5. Por último, siguiendo la ruta: `src/main/java/com/pe/idat/saas_libros/saas_libros`, ejecutar SaasLibrosApplication.java