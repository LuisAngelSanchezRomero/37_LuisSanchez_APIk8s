-- Crear tabla personas
CREATE TABLE IF NOT EXISTS personas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(250) NOT NULL,
    apellido VARCHAR(250) NOT NULL,
    email VARCHAR(250) NOT NULL
);

INSERT INTO personas (nombre, apellido, email) VALUES ('Luis', 'Sanchez', 'luis.sanchez@vallegrande.edu.pe');
INSERT INTO personas (nombre, apellido, email) VALUES ('Jose', 'Gonzales', 'jose.gonzales@vallegrande.edu.pe');