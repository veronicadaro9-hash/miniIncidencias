# MiniIncidencias

Aplicación web desarrollada en Java para la gestión de incidencias, conectada a una base de datos MariaDB.

## Descripción

MiniIncidencias es un proyecto desarrollado como práctica de programación web. Permite consultar y registrar incidencias mediante una aplicación web.

## Funcionalidades

- Consulta y listado de incidencias.
- Registro de nuevas incidencias.
- Asignación de aula a cada incidencia.
- Almacenamiento de la información en una base de datos.

## Tecnologías utilizadas

- **Java**
- **Apache Tomcat 11**
- **Servlets**
- **JSP**
- **JDBC**
- **MariaDB**
- **MariaDB Connector/J**
- **Maven**
- **HTML**
- **CSS**
- **JavaScript**
- **NetBeans**
- **Git y GitHub**

## Estructura del proyecto

```text
miniIncidencias/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── dao/
│       │   │   ├── Conexion.java
│       │   │   └── IncidenciaDAO.java
│       │   │
│       │   ├── modelo/
│       │   │   └── Incidencia.java
│       │   │
│       │   └── web/
│       │       ├── IncidenciasServlet.java
│       │       └── Servidor.java
│       │
│       └── webapp/
│           ├── WEB-INF/
│           ├── estilos.css
│           ├── incidencias.js
│           └── index.html
│
├── README.md
├── cambios.sql
├── nb-configuration.xml
└── pom.xml
```

## Base de datos

El proyecto utiliza MariaDB para almacenar la información de las incidencias.

La conexión se configura en `src/main/java/dao/Conexion.java`.

Configuración utilizada en desarrollo:

- Servidor: `localhost`
- Puerto: `3306`
- Base de datos: `miniincidencias`
- Usuario: `root`
- Contraseña: vacía.

El repositorio incluye el archivo `cambios.sql`, que recoge modificaciones realizadas en la estructura de la base de datos.

## Instalación y ejecución

### Requisitos previos

- Java JDK.
- Apache NetBeans.
- MariaDB.
- Maven.

### 1. Clonar el repositorio

```bash
git clone https://github.com/veronicadaro9-hash/miniIncidencias.git
```

### 2. Preparar la base de datos

- Iniciar el servidor MariaDB.
- Crear una base de datos llamada `miniincidencias`.
- Crear la tabla `incidencia` con los campos necesarios para el funcionamiento de la aplicación.
- Aplicar las modificaciones del archivo `cambios.sql` si todavía no están realizadas.

### 3. Configurar la conexión

Abrir el archivo `Conexion.java` y comprobar que los datos de conexión coinciden con la configuración local de MariaDB.

Si se utiliza otro usuario, contraseña o puerto, será necesario actualizar los valores correspondientes.

### 4. Abrir el proyecto

- Abrir NetBeans.
- Seleccionar **File → Open Project**.
- Elegir la carpeta del proyecto clonado.

### 5. Ejecutar la aplicación

Ejecutar el proyecto desde NetBeans.

Acceder desde el navegador a:

```text
http://localhost:8080/miniincidencias/incidencias
```

## Objetivo del proyecto

Aplicar conocimientos de programación orientada a objetos, desarrollo web con Java, acceso a bases de datos y arquitectura basada en Servlets y JSP.

---

**Proyecto realizado como parte de mi formación en desarrollo de aplicaciones web.**
