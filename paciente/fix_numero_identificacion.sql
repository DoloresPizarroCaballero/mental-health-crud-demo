-- Script para cambiar el tipo de columna NUMEROIDENTIFICACION de INT a BIGINT
-- Ejecutar este script en MySQL para resolver el error de truncación

USE consultorio;

-- Cambiar el tipo de columna de INT a BIGINT
ALTER TABLE paciente MODIFY COLUMN NUMEROIDENTIFICACION BIGINT;

-- Verificar que el cambio se aplicó correctamente
DESCRIBE paciente;

-- Mostrar información sobre la tabla
SHOW CREATE TABLE paciente;

