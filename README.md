# PROYECTO MUNDIAL 2026

**Sistema de administración de información del Mundial 2026**

## DESCRIPCIÓN

El proyecto **Mundial 2026** es una aplicación desarrollada con Java y Spring Boot, conectada a una base de datos MySQL.

Su objetivo es administrar la información relacionada con los grupos y fases, árbitros, partidos y la asignación de árbitros a los partidos.

## TECNOLOGÍAS UTILIZADAS

- **Java 21**
- **Spring Boot 4.2.0**
- **Maven**
- **MySQL**
- **Spring Data JPA**
- **JdbcTemplate**
- **Lombok**
- **IntelliJ IDEA**

## ESTRUCTURA DEL PROYECTO

La aplicación se encuentra organizada en los siguientes paquetes:

- **controller:** contiene los controladores encargados de recibir las solicitudes.
- **dto:** contiene los objetos utilizados para transferir información.
- **entity:** contiene las entidades relacionadas con la base de datos.
- **exception:** contiene el manejo de excepciones.
- **repository:** contiene las operaciones de acceso a datos.
- **service:** contiene la lógica principal del sistema.

## MÓDULOS DEL SISTEMA

**1. GRUPO / FASE**

Administra la información relacionada con los grupos y las fases del torneo.

**2. ÁRBITRO**

Permite gestionar la información de los árbitros registrados en el sistema.

**3. PARTIDO**

Administra la información de los partidos del Mundial 2026.

**4. PARTIDO-ÁRBITRO**

Permite gestionar la relación entre los partidos y los árbitros asignados.

## REQUISITOS PARA EJECUTAR EL PROYECTO

- Tener instalado **Java JDK 21**.
- Tener instalado **MySQL Server**.
- Contar con **IntelliJ IDEA**.
- Tener configurado **Maven**.
- Contar con el archivo SQL de la base de datos.

## INSTALACIÓN

1. Descargar o copiar el proyecto en el equipo.
2. Abrir la carpeta `proyecto_mundial_2026` desde IntelliJ IDEA.
3. Esperar a que Maven cargue las dependencias.
4. Crear la base de datos en MySQL.
5. Ejecutar el archivo SQL correspondiente.
6. Configurar las credenciales de conexión en `application.properties`.
7. Ejecutar la clase principal `BackendCrudApplication.java`.

## EJECUCIÓN

Una vez configurado el proyecto, iniciar la aplicación desde IntelliJ IDEA utilizando el botón **Run**.

Para comprobar su funcionamiento, se pueden utilizar herramientas como **Postman** para enviar solicitudes HTTP a los endpoints disponibles.

## OBJETIVO DEL PROYECTO

Desarrollar un sistema que permita organizar y administrar información del Mundial 2026 mediante una aplicación estructurada por módulos, facilitando el registro, consulta, actualización y eliminación de datos.

## AUTORÍA

**Proyecto:** Mundial 2026  
**Tecnología principal:** Java / Spring Boot  
**Base de datos:** MySQL