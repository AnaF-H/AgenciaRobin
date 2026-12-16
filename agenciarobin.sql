CREATE DATABASE agencia_robin;
USE agencia_robin;

CREATE TABLE tipo_ayudante (
    id INT PRIMARY KEY,
    nombre VARCHAR(20)
);

CREATE TABLE heroe (
    alias VARCHAR(30) PRIMARY KEY,
    ciudad VARCHAR(30),
    nivel_amenaza INT
);

CREATE TABLE ayudante (
    codigo VARCHAR(7) PRIMARY KEY,
    alias VARCHAR(30),
    anios_experiencia INT,
    casos_resueltos INT,
    estado VARCHAR(20),
    heroe_alias VARCHAR(30),
    tipo_id INT,
    FOREIGN KEY (heroe_alias) REFERENCES heroe(alias),
    FOREIGN KEY (tipo_id) REFERENCES tipo_ayudante(id)
);

CREATE TABLE intelecto (
    ayudante_codigo VARCHAR(7) PRIMARY KEY,
    nivel_estrategia INT,
    defensa INT,
    FOREIGN KEY (ayudante_codigo) REFERENCES ayudante(codigo)
);

CREATE TABLE fuerza_bruta (
    ayudante_codigo VARCHAR(7) PRIMARY KEY,
    resistencia INT,
    manejo_armas INT,
    FOREIGN KEY (ayudante_codigo) REFERENCES ayudante(codigo)
);

CREATE TABLE liderazgo (
    ayudante_codigo VARCHAR(7) PRIMARY KEY,
    nivel_liderazgo INT,
    agilidad INT,
    FOREIGN KEY (ayudante_codigo) REFERENCES ayudante(codigo)
);

CREATE TABLE artes_marciales (
    ayudante_codigo VARCHAR(7) PRIMARY KEY,
    nivel_combate INT,
    disciplina INT,
    FOREIGN KEY (ayudante_codigo) REFERENCES ayudante(codigo)
);

INSERT INTO tipo_ayudante (id, nombre) VALUES (1, 'Intelecto');
INSERT INTO tipo_ayudante (id, nombre) VALUES (2, 'Fuerza Bruta');
INSERT INTO tipo_ayudante (id, nombre) VALUES (3, 'Liderazgo');
INSERT INTO tipo_ayudante (id, nombre) VALUES (4, 'Artes Marciales');

INSERT INTO heroe (alias, ciudad, nivel_amenaza) VALUES ('Batman', 'Gotham', 5);

INSERT INTO ayudante (codigo, alias, anios_experiencia, casos_resueltos, estado, heroe_alias, tipo_id)
VALUES ('AYU-001', 'Dick', 8, 150, 'Reclutado', 'Batman', 3);
INSERT INTO liderazgo (ayudante_codigo, nivel_liderazgo, agilidad) VALUES ('AYU-001', 9, 10);

INSERT INTO ayudante (codigo, alias, anios_experiencia, casos_resueltos, estado, heroe_alias, tipo_id)
VALUES ('AYU-002', 'Jason', 6, 120, 'Reclutado', 'Batman', 2);
INSERT INTO fuerza_bruta (ayudante_codigo, resistencia, manejo_armas) VALUES ('AYU-002', 300, 9);

INSERT INTO ayudante (codigo, alias, anios_experiencia, casos_resueltos, estado, heroe_alias, tipo_id)
VALUES ('AYU-003', 'Tim', 5, 100, 'Reclutado', 'Batman', 1);
INSERT INTO intelecto (ayudante_codigo, nivel_estrategia, defensa) VALUES ('AYU-003', 9, 8);

INSERT INTO ayudante (codigo, alias, anios_experiencia, casos_resueltos, estado, heroe_alias, tipo_id)
VALUES ('AYU-004', 'Damian', 4, 80, 'Reclutado', 'Batman', 4);
INSERT INTO artes_marciales (ayudante_codigo, nivel_combate, disciplina) VALUES ('AYU-004', 10, 9);