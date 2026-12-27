USE miniincidencias;

ALTER TABLE incidencia
ADD COLUMN aula VARCHAR(20) NOT NULL DEFAULT '';

UPDATE incidencia
SET aula = 'Aula 1';
