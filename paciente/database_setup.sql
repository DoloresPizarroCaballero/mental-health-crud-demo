-- =====================================================
-- SCRIPT DE CONFIGURACIÓN DE BASE DE DATOS
-- Sistema de Gestión de Pacientes
-- =====================================================

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS paciente 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Usar la base de datos
USE paciente;

-- Crear tabla paciente
CREATE TABLE IF NOT EXISTS paciente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    tipoIdentificacion VARCHAR(20) NOT NULL DEFAULT 'DNI',
    numeroIdentificacion BIGINT NOT NULL,
    diagnostico VARCHAR(200),
    cud VARCHAR(20),
    UNIQUE KEY unique_documento (tipoIdentificacion, numeroIdentificacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insertar datos de ejemplo (opcional)
INSERT INTO paciente (nombre, apellido, tipoIdentificacion, numeroIdentificacion, diagnostico, cud) VALUES
('Juan', 'Pérez', 'DNI', 12345678, 'Ansiedad generalizada', 'CUD001'),
('María', 'González', 'DNI', 87654321, 'Depresión mayor', 'CUD002'),
('Carlos', 'López', 'CUIT', 20123456789, 'Trastorno bipolar', 'CUD003');

-- Verificar estructura de la tabla
DESCRIBE paciente;

-- Mostrar datos insertados
SELECT * FROM paciente;
