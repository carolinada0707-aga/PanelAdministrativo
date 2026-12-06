Sistema de Gestión y Facturación – PanelAdministrativo

Asignatura: Programación Orientada a Objetos  
Institución: Universitaria Tecnológica de Santander (UTS)  
Integrantes: Thaliana Delgado Iza y Diana Carolina Duarte Agamez  
Repositorio: [https://github.com/carolinada0707-aga/PanelAdministrativo]
(https://github.com/carolinada0707-aga/PanelAdministrativo)



1. Descripción General del Proyecto
PanelAdministrativo es una aplicación de escritorio desarrollada en Java SE con interfaz gráfica Swing y persistencia de datos en SQLite. El sistema permite administrar de manera centralizada el catálogo de productos, el registro de clientes, el control de inventario y el proceso completo de emisión y consulta de facturas.

2. Objetivos del Sistema
Objetivo General: Implementar un software de gestión comercial y facturación aplicando los principios de Programación Orientada a Objetos (encapsulamiento, modularidad, separación por capas) y el patrón de diseño DAO (Data Access Object).
Objetivos Específicos:
  - Gestionar operaciones CRUD (Crear, Consultar, Actualizar, Eliminar) sobre clientes y productos.
  - Automatizar el cálculo de totales y la actualización del stock disponible en tiempo real al emitir cada factura.
  - Proveer un módulo de consulta histórica de facturas emitidas y su detalle asociado.

3. Tecnologías y Herramientas Utilizadas
Lenguaje: Java (JDK)
Entorno de Desarrollo (IDE): Apache NetBeans
Interfaz Gráfica: Java Swing (‘JFrame’, formularios modales, ‘JTable’, ‘JOptionPane’)
Motor de Base de Datos: SQLite mediante controlador JDBC (‘sqlite-jdbc’)
Control de Versiones: Git y GitHub

4. Arquitectura del Proyecto
El código fuente está organizado siguiendo una arquitectura por capas que separa la interfaz visual de la lógica de acceso a datos:
- Capa de Modelo (Entidades): Clases Java que representan las tablas del negocio (‘Cliente’, ‘Producto’, ‘Factura’, ‘Usuario’).
- Capa de Acceso a Datos (DAO): Clases encargadas de ejecutar las sentencias SQL y transacciones JDBC hacia SQLite (‘Conexión’, ‘ClienteDAO’, ‘ProductoDAO’, ‘FacturaDAO’, ‘UsuarioDAO’).
- Capa de Vista (GUI): Formularios Swing que componen el menú administrativo principal (‘PanelAdministrativo’), inicio de sesión, gestión de clientes, gestión de productos, registro de ventas y visualización de facturas emitidas (‘FacturasEmitidasForm’).

5. Funcionalidades Principales
   1. Gestión de Clientes: Registro, edición, búsqueda y eliminación de clientes identificando documento, nombre, correo y celular.
   2. Gestión de Productos e Inventario: Administración de códigos, nombres, precios unitarios y existencias en bodega.
   3. Emisión de Facturas: Selección de cliente y productos, validación de stock disponible, cálculo automático de subtotales y total general, guardado transaccional de cabecera y detalle, y descuento automático en el inventario.
   4. Consulta de Facturas Emitidas (‘FacturasEmitidasForm’): Listado en tabla (‘JTable’) de las ventas realizadas con filtrado y visualización de los productos incluidos en cada factura.

6. Estructura del Repositorio

PanelAdministrativo/
├──build/
├──dist/
├──nbproject/		#Configuración del Proyecto NetBeans
├── src/                               # Código fuente Java (Modelos, DAOs y Formularios Swing)
├──.gitignore.txt                #Archivos compilados y temporales de NetBeans
├── script_base_de_datos_sqlite      # Script de creación de tablas y datos inicialesSQLite
├── readme_Del_repositorio    #Documento descriptivo general del proyecto
└── README.md                          # Documentación principal en GitHub


7. Instrucciones de Ejecución
   1. Clonar o descargar el repositorio desde GitHub.
   2. Abrir el proyecto en Apache NetBeans (‘File -> Open Project’).
   3. Verificar que el conector ‘sqlite-jdbc’ esté agregado en la sección Libraries del proyecto.
   4. Ejecutar el script ‘script_base_de_datod_sqlite’ si se desea inicializar una base de datos limpia en SQLite.
   5. Ejecutar la clase principal ‘PanelAdministrativo’.
