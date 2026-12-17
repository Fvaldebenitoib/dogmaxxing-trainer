CREATE DATABASE dogmaxxing_trainer;

USE dogmaxxing_trainer;

CREATE TABLE dogmaxxing_trainer.jugador(
    id_jugador INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(60) NOT NULL UNIQUE,
    nivel INT NOT NULL DEFAULT 1 CHECK(nivel >= 1),
    monedas INT NOT NULL DEFAULT 0 CHECK(monedas >= 0)
);

CREATE TABLE dogmaxxing_trainer.perro(
    chip INT AUTO_INCREMENT PRIMARY KEY,
    id_jugador INT NOT NULL,
    nombre VARCHAR(60) NOT NULL,
    raza VARCHAR(80) NOT NULL,
    edad_meses INT NOT NULL CHECK(edad_meses >= 0),
    peso_kg DECIMAL(6,2) NOT NULL CHECK(peso_kg > 0),
    altura_cm DECIMAL(5,2) NOT NULL CHECK(altura_cm > 0),
    tipo VARCHAR(20) NOT NULL CHECK(tipo IN ('pequeno','mediano','grande')),
    nivel INT NOT NULL DEFAULT 1 CHECK(nivel >= 1),
    energia INT NOT NULL CHECK(energia BETWEEN 0 AND 100),
    salud INT NOT NULL CHECK(salud BETWEEN 0 AND 100),
    felicidad INT NOT NULL CHECK(felicidad BETWEEN 0 AND 100),
    estado INT NOT NULL DEFAULT 1 CHECK(estado IN (1,2,3)),
    monedas_calculadas INT NOT NULL DEFAULT 0 CHECK(monedas_calculadas >= 0),
    agilidad INT NULL CHECK(agilidad BETWEEN 1 AND 100),
    sociabilidad INT NULL CHECK(sociabilidad BETWEEN 1 AND 100),
    resistencia INT NULL CHECK(resistencia BETWEEN 1 AND 100),
    obediencia INT NULL CHECK(obediencia BETWEEN 1 AND 100),
    fuerza INT NULL CHECK(fuerza BETWEEN 1 AND 100),
    proteccion INT NULL CHECK(proteccion BETWEEN 1 AND 100),

    CONSTRAINT perro_jugador_fk
    FOREIGN KEY(id_jugador) REFERENCES jugador(id_jugador),
    CHECK((tipo = 'pequeno' AND altura_cm <= 30)
       OR (tipo = 'mediano' AND altura_cm > 30 AND altura_cm <= 50)
       OR (tipo = 'grande' AND altura_cm > 50))
);

INSERT INTO dogmaxxing_trainer.jugador VALUES(NULL, 'Felipe', 1, 0);
INSERT INTO dogmaxxing_trainer.jugador VALUES(NULL, 'Martin', 1, 0);

INSERT INTO dogmaxxing_trainer.perro VALUES(1000, 1, 'Luna', 'Borador', 12, 5.2, 46, 'mediano', 1, 100, 100, 100, 1, 28, NULL, NULL, 80, 90, NULL, NULL);
INSERT INTO dogmaxxing_trainer.perro VALUES(NULL, 1, 'Drako', 'Mestizo', 24, 30, 55, 'grande', 1, 100, 100, 100, 1, 37, NULL, NULL, NULL, NULL, 75, 85);
INSERT INTO dogmaxxing_trainer.perro VALUES(NULL, 2, 'Rocky', 'Golden retriever', 36, 32, 60, 'grande', 1, 100, 100, 100, 1, 39, NULL, NULL, NULL, NULL, 95, 80);
INSERT INTO dogmaxxing_trainer.perro VALUES(NULL, 2, 'Kimbu', 'Mestizo', 18, 4, 25, 'pequeno', 1, 100, 100, 100, 1, 17, 70, 90, NULL, NULL, NULL, NULL);
INSERT INTO dogmaxxing_trainer.perro VALUES(NULL, 1, 'Bjorn', 'Pastor alemán', 36, 38, 64, 'grande', 1, 100, 100, 100, 1, 39, NULL, NULL, NULL, NULL, 90, 95);
INSERT INTO dogmaxxing_trainer.perro VALUES(NULL, 1, 'Emma', 'Pastor alemán', 60, 28, 48, 'mediano', 1, 100, 100, 100, 1, 28, NULL, NULL, 85, 90, NULL, NULL);
INSERT INTO dogmaxxing_trainer.perro VALUES(NULL, 1, 'Celia', 'Mestizo', 96, 15, 42, 'mediano', 1, 100, 100, 100, 1, 27, NULL, NULL, 70, 85, NULL, NULL);

SELECT chip, monedas_calculadas FROM perro;
