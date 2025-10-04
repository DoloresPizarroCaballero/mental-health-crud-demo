-- Script para cambiar el nombre de la columna NUMEROIDENTIFICACION a NUMERODOCUMENTO
-- Ejecutar este script en MySQL para resolver el error de columna desconocida

USE paciente;

-- Cambiar el nombre de la columna de NUMEROIDENTIFICACION a NUMERODOCUMENTO
ALTER TABLE paciente CHANGE COLUMN NUMEROIDENTIFICACION NUMERODOCUMENTO BIGINT;

-- Verificar que el cambio se aplicó correctamente
DESCRIBE paciente;

-- Mostrar información sobre la tabla
SHOW CREATE TABLE paciente;

