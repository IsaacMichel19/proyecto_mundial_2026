# MANUAL DE INSTALACIÓN
## PROYECTO MUNDIAL 2026

**1. INTRODUCCIÓN**

El presente manual tiene como objetivo explicar los pasos necesarios para instalar, configurar y ejecutar el proyecto **Mundial 2026** en un equipo de cómputo.

El sistema fue desarrollado utilizando **Java 21**, **Spring Boot 4.2.0**, **Maven** y **MySQL**.

**2. REQUISITOS DEL SISTEMA**

Antes de comenzar con la instalación, es necesario contar con los siguientes programas:

- **Java JDK 21:** entorno necesario para ejecutar el proyecto.
- **IntelliJ IDEA:** entorno de desarrollo para abrir y ejecutar el código.
- **MySQL Server:** sistema gestor de base de datos.
- **MySQL Workbench:** herramienta para administrar la base de datos.
- **Maven:** herramienta para administrar las dependencias del proyecto.

**3. CONFIGURACIÓN DE LA BASE DE DATOS**

1. Abrir MySQL Workbench.
2. Conectarse al servidor MySQL.
3. Crear o seleccionar la base de datos correspondiente al proyecto.
4. Ejecutar el archivo SQL proporcionado con el proyecto.
5. Verificar que las tablas y procedimientos almacenados se hayan creado correctamente.

**4. CONFIGURACIÓN DEL PROYECTO**

1. Abrir IntelliJ IDEA.
2. Seleccionar la opción **Open**.
3. Buscar la carpeta del proyecto `proyecto_mundial_2026`.
4. Esperar a que Maven descargue las dependencias necesarias.
5. Abrir el archivo `application.properties`, ubicado dentro de `src/main/resources`.
6. Configurar los datos de conexión a MySQL.

**Ejemplo de configuración:**

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/nombre_base_datos
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=none
```

**Nota:** Reemplazar `nombre_base_datos`, `TU_USUARIO` y `TU_CONTRASEÑA` por los datos correspondientes al entorno de instalación.

**5. INSTALACIÓN DE DEPENDENCIAS**

Dentro de IntelliJ IDEA, abrir la ventana de Maven y seleccionar la opción para recargar el proyecto.

También se puede ejecutar el siguiente comando desde la terminal, dentro de la carpeta del proyecto:

```bash
mvn clean install
```

**6. EJECUCIÓN DEL SISTEMA**

1. Abrir la clase principal `BackendCrudApplication.java`.
2. Presionar el botón **Run**.
3. Esperar a que Spring Boot inicie correctamente.
4. Revisar la consola para confirmar que la aplicación se encuentre ejecutándose.

**7. PRUEBAS DEL SISTEMA**

Para comprobar el funcionamiento del sistema, se pueden realizar solicitudes HTTP utilizando Postman.

Los módulos principales del proyecto son:

- **Grupo/Fase**
- **Árbitro**
- **Partido**
- **Partido-Árbitro**

Se deben probar las operaciones disponibles de cada módulo, como consultar, registrar, actualizar y eliminar información, según los endpoints implementados.

**8. SOLUCIÓN DE PROBLEMAS COMUNES**

- **Error de conexión con MySQL:** verificar que el servidor esté encendido y que los datos de conexión sean correctos.
- **Error de dependencias:** recargar Maven y ejecutar nuevamente la instalación.
- **Error de Java:** comprobar que esté instalado JDK 21 y que IntelliJ lo tenga configurado.
- **Error al iniciar el proyecto:** revisar la consola para identificar la clase o configuración que presenta el problema.

**9. FINALIZACIÓN**

Una vez completados estos pasos, el proyecto estará configurado para ejecutarse en el entorno local, siempre que la base de datos y las dependencias se encuentren correctamente instaladas.