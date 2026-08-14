# Sistema de Gestión de Productos y Proveedores

Aplicación de escritorio desarrollada en Java Swing para la gestión de información de una bodega, utilizando SQL Server como sistema gestor de base de datos y JDBC para la conexión entre la aplicación y la base de datos.

## Descripción 

El sistema permite gestionar diferentes procesos relacionados a una bodega, incluyendo productos, proveedores y categorías de productos.

## Tecnologías utilizadas

- Java Swing
- JDBC
- SQL Server
- Git / Github

## Funcionalidades

### Autenticación

- Inicio de sesión mediante correo electrónico y contraseña.
- Validación de credenciales almacenadas en la base de datos.
- Contraseñas almacenadas mediante hash.

### Gestión de productos

- Registrar producto.
- Buscar producto.
- Modificar producto.
- Eliminar producto.

### Gestión de categorías de productos

- Registrar categoría.
- Buscar categoría.
- Modificar categoría.
- Eliminar categoría.

### Gestión de proveedores

- Registrar proveedor.
- Buscar proveedor.
- Modificar proveedor.
- Eliminar proveedor.

## Base de datos

La base de datos BODEGA fue desarrollada en SQL Server e incluye entidades relacionadas con:

- Empleados
- Cargos
- Clientes
- Categorías
- Marcas
- Proveedores
- Productos
- Inventario
- Pedidos
- Detalle de pedidos
- Ventas
- Comprobantes de pago
- Boletas
- Facturas

También se incluyen consultas SQL, relaciones entre tablas, funciones de agrupamiento y procedimientos almacenados.

## Mi participación

La base de datos BODEGA fue desarrollada como parte de un trabajo académico grupal.

A partir de esta base de datos, cada integrante desarrolló de manera individual su propia aplicación en Java Swing, trabajando con las entidades que le fueron asignadas. Por este motivo, cada aplicación cuenta con su propio diseño de interfaz, estructura de código y lógica de implementación.

En mi caso, desarrollé una aplicación enfocada en la gestión de productos, categorías y proveedores, además de implementar el diseño de la interfaz y el sistema de inicio de sesión.

Mis principales aportes fueron:

- Diseño de la interfaz gráfica.
- Implementación del sistema de autenticación.
- Desarrollo del CRUD de productos.
- Desarrollo del CRUD de categorías.
- Desarrollo del CRUD de proveedores.
- Conexión de Java con SQL Server mediante JDBC.

## Proyecto académico

Desarrollado durante mi formación en SENATI como parte de un proyecto grupal de base de datos y posteriormente complementado con una aplicación Java Swing desarrollada de manera individual.

## Nota

Los datos utilizados en la base de datos son ficticios y se incluyen únicamente para realizar pruebas del sistema.