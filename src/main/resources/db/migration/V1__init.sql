-- V1__init.sql
CREATE TABLE IF NOT EXISTS moto (
    id SERIAL PRIMARY KEY,
    placa VARCHAR(10) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    status VARCHAR(20) NOT NULL
);

INSERT INTO moto (placa, modelo, status) VALUES
('ABC1D23', 'CG 160', 'DISPONIVEL'),
('XYZ9K88', 'YBR 125', 'EM_USO');
