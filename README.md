# Taller 1 corregido – CRUD con MySQL

Este proyecto corresponde al Taller 1 de la Unidad 2 y consiste en el desarrollo de una API REST utilizando Spring Boot y MySQL. El sistema permite gestionar información relacionada con personas, empresas operadoras, servicios petroleros y solicitudes de servicio.

## Tecnologías utilizadas
- Java.
- Spring Boot.
- Spring Data JPA.
- MySQL.
- Maven.

## Funcionalidades
La aplicación implementa operaciones CRUD mediante una API REST:
- Listar registros.
- Buscar por identificador.
- Registrar nuevos datos.
- Actualizar información.
- Eliminar registros.

## Base de datos
La aplicación se conecta a una base de datos MySQL llamada "petroserv_db". Las tablas se generan automáticamente mediante JPA al ejecutar el proyecto.

## Pruebas
Los endpoints fueron probados utilizando Postman y el navegador web, validando el correcto funcionamiento de las operaciones CRUD y la conexión a la base de datos.
