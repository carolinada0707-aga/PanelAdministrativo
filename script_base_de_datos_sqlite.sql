PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS CLIENTES (
    id_cliente INTEGER PRIMARY KEY AUTOINCREMENT,
    documento TEXT NOT NULL UNIQUE,
    nombre_cli TEXT NOT NULL,
    correo_cli TEXT,
    celular TEXT
);

CREATE TABLE IF NOT EXISTS PRODUCTOS (
    id_prod INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre_prod TEXT NOT NULL UNIQUE,
    precio_unitario REAL NOT NULL DEFAULT 0,
    stock INTEGER NOT NULL DEFAULT 100
);

CREATE TABLE IF NOT EXISTS FACTURAS (
    id_fact INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
    numero_fact TEXT NOT NULL,
    cliente TEXT NOT NULL,
    fecha_fact TEXT NOT NULL,
    total_factura REAL NOT NULL
);

CREATE TABLE IF NOT EXISTS DETALLE_FACTURA (
    id_detalle INTEGER PRIMARY KEY AUTOINCREMENT,
    numero_fact TEXT NOT NULL,
    producto TEXT NOT NULL,
    cantidad INTEGER NOT NULL,
    precio_unitario REAL NOT NULL,
    subtotal REAL NOT NULL,
    FOREIGN KEY (numero_fact) REFERENCES FACTURAS(numero_fact)
);

CREATE TABLE IF NOT EXISTS USUARIOS (
    id_usuario INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    correo TEXT NOT NULL,
    rol TEXT NOT NULL,
    password TEXT NOT NULL DEFAULT 1234
);

INSERT OR IGNORE INTO CLIENTES (id_cliente, documento, nombre_cli, correo_cli, celular)
VALUES
    (1, '10000001', 'Cliente Mostrador', 'mostrador@ejemplo.com', '3000000000');

INSERT OR IGNORE INTO PRODUCTOS (id_prod, nombre_prod, precio_unitario, stock)
VALUES
    (1, 'Producto Ejemplo 1', 15000.0, 20),
    (2, 'Producto Ejemplo 2', 25000.0, 15);

INSERT OR IGNORE INTO USUARIOS (id_usuario, nombre, correo, rol, password)
VALUES
    (1, 'Thaliana', 'thaliana@admin.com', 'Administrador', '1226' );