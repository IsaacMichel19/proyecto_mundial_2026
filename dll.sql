-- 1. CREACIÓN DE LA BASE DE DATOS Y SELECCIÓN
CREATE DATABASE IF NOT EXISTS mundial_2026;
USE mundial_2026;

-- =========================================================
-- TABLAS (12 ENTIDADES)
-- =========================================================

-- 1. Seleccion
CREATE TABLE IF NOT EXISTS seleccion (
                                         id_seleccion INT AUTO_INCREMENT PRIMARY KEY,
                                         nombre VARCHAR(100) NOT NULL,
    confederacion VARCHAR(50) NOT NULL,
    ranking_fifa INT NOT NULL,
    estado_torneo VARCHAR(60) NOT NULL DEFAULT 'Clasificado a 16vos'
    );

-- 2. Jugador
CREATE TABLE IF NOT EXISTS jugador (
                                       id_jugador INT AUTO_INCREMENT PRIMARY KEY,
                                       nombre VARCHAR(120) NOT NULL,
    dorsal INT NOT NULL,
    posicion VARCHAR(30) NOT NULL,
    id_seleccion INT NOT NULL,
    CONSTRAINT fk_jugador_seleccion FOREIGN KEY (id_seleccion)
    REFERENCES seleccion(id_seleccion) ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- 3. Entrenador
CREATE TABLE IF NOT EXISTS entrenador (
                                          id_entrenador INT AUTO_INCREMENT PRIMARY KEY,
                                          nombre VARCHAR(120) NOT NULL,
    rol VARCHAR(60) NOT NULL,
    id_seleccion INT NOT NULL,
    CONSTRAINT fk_entrenador_seleccion FOREIGN KEY (id_seleccion)
    REFERENCES seleccion(id_seleccion) ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- 4. Reporte_Medico
CREATE TABLE IF NOT EXISTS reporte_medico (
                                              id_reporte INT AUTO_INCREMENT PRIMARY KEY,
                                              diagnostico VARCHAR(200) NOT NULL,
    dias_baja INT NOT NULL DEFAULT 0,
    id_jugador INT NOT NULL,
    CONSTRAINT fk_reporte_jugador FOREIGN KEY (id_jugador)
    REFERENCES jugador(id_jugador) ON UPDATE CASCADE ON DELETE CASCADE
    );

-- 5. Grupo_Fase
CREATE TABLE IF NOT EXISTS grupo_fase (
                                          id_fase INT AUTO_INCREMENT PRIMARY KEY,
                                          nombre_fase VARCHAR(60) NOT NULL
    );

-- 6. Ciudad_Sede
CREATE TABLE IF NOT EXISTS ciudad_sede (
                                           id_ciudad INT AUTO_INCREMENT PRIMARY KEY,
                                           nombre VARCHAR(100) NOT NULL,
    pais VARCHAR(80) NOT NULL
    );

-- 7. Estadio
CREATE TABLE IF NOT EXISTS estadio (
                                       id_estadio INT AUTO_INCREMENT PRIMARY KEY,
                                       nombre VARCHAR(120) NOT NULL,
    capacidad INT NOT NULL,
    id_ciudad INT NOT NULL,
    CONSTRAINT fk_estadio_ciudad FOREIGN KEY (id_ciudad)
    REFERENCES ciudad_sede(id_ciudad) ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- 8. Arbitro
CREATE TABLE IF NOT EXISTS arbitro (
                                       id_arbitro INT AUTO_INCREMENT PRIMARY KEY,
                                       nombre VARCHAR(120) NOT NULL,
    nacionalidad VARCHAR(80) NOT NULL,
    categoria VARCHAR(60) NOT NULL
    );

-- 9. Partido
CREATE TABLE IF NOT EXISTS partido (
                                       id_partido INT AUTO_INCREMENT PRIMARY KEY,
                                       id_fase INT NOT NULL,
                                       id_estadio INT NOT NULL,
                                       id_seleccion_local INT NOT NULL,
                                       id_seleccion_visitante INT NOT NULL,
                                       id_seleccion_ganadora INT NULL,
                                       fecha_hora DATETIME NOT NULL,
                                       resultado VARCHAR(50) NOT NULL,
    CONSTRAINT fk_partido_fase FOREIGN KEY (id_fase)
    REFERENCES grupo_fase(id_fase) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_partido_estadio FOREIGN KEY (id_estadio)
    REFERENCES estadio(id_estadio) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_partido_local FOREIGN KEY (id_seleccion_local)
    REFERENCES seleccion(id_seleccion) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_partido_visitante FOREIGN KEY (id_seleccion_visitante)
    REFERENCES seleccion(id_seleccion) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_partido_ganadora FOREIGN KEY (id_seleccion_ganadora)
    REFERENCES seleccion(id_seleccion) ON UPDATE CASCADE ON DELETE SET NULL
    );

-- 10. Partido_Arbitro
CREATE TABLE IF NOT EXISTS partido_arbitro (
                                               id_partido_arbitro INT AUTO_INCREMENT PRIMARY KEY,
                                               id_partido INT NOT NULL,
                                               id_arbitro INT NOT NULL,
                                               rol_desempenado VARCHAR(60) NOT NULL,
    CONSTRAINT fk_pa_partido FOREIGN KEY (id_partido)
    REFERENCES partido(id_partido) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_pa_arbitro FOREIGN KEY (id_arbitro)
    REFERENCES arbitro(id_arbitro) ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- 11. Aficionado
CREATE TABLE IF NOT EXISTS aficionado (
                                          id_aficionado INT AUTO_INCREMENT PRIMARY KEY,
                                          nombre VARCHAR(120) NOT NULL,
    pasaporte VARCHAR(40) NOT NULL UNIQUE,
    nacionalidad VARCHAR(80) NOT NULL
    );

-- 12. Boleto
CREATE TABLE IF NOT EXISTS boleto (
                                      id_boleto INT AUTO_INCREMENT PRIMARY KEY,
                                      asiento VARCHAR(20) NOT NULL,
    zona VARCHAR(60) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    id_partido INT NOT NULL,
    id_aficionado INT NOT NULL,
    CONSTRAINT fk_boleto_partido FOREIGN KEY (id_partido)
    REFERENCES partido(id_partido) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_boleto_aficionado FOREIGN KEY (id_aficionado)
    REFERENCES aficionado(id_aficionado) ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- =========================================================
-- STORED PROCEDURES (CRUD PARA LAS 12 TABLAS)
-- =========================================================

DELIMITER //

-- 1. SELECCION
DROP PROCEDURE IF EXISTS sp_crear_seleccion //
CREATE PROCEDURE sp_crear_seleccion(IN p_nombre VARCHAR(100), IN p_conf VARCHAR(50), IN p_rank INT, IN p_estado VARCHAR(60))
BEGIN
INSERT INTO seleccion(nombre, confederacion, ranking_fifa, estado_torneo)
VALUES (p_nombre, p_conf, p_rank, p_estado);
END //

DROP PROCEDURE IF EXISTS sp_listar_selecciones //
CREATE PROCEDURE sp_listar_selecciones()
BEGIN
SELECT * FROM seleccion;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_seleccion //
CREATE PROCEDURE sp_actualizar_seleccion(IN p_id INT, IN p_nombre VARCHAR(100), IN p_conf VARCHAR(50), IN p_rank INT, IN p_estado VARCHAR(60))
BEGIN
UPDATE seleccion SET nombre = p_nombre, confederacion = p_conf, ranking_fifa = p_rank, estado_torneo = p_estado
WHERE id_seleccion = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_seleccion //
CREATE PROCEDURE sp_eliminar_seleccion(IN p_id INT)
BEGIN
DELETE FROM seleccion WHERE id_seleccion = p_id;
END //

-- 2. JUGADOR
DROP PROCEDURE IF EXISTS sp_crear_jugador //
CREATE PROCEDURE sp_crear_jugador(IN p_nombre VARCHAR(120), IN p_dorsal INT, IN p_pos VARCHAR(30), IN p_id_sel INT)
BEGIN
INSERT INTO jugador(nombre, dorsal, posicion, id_seleccion)
VALUES (p_nombre, p_dorsal, p_pos, p_id_sel);
END //

DROP PROCEDURE IF EXISTS sp_listar_jugadores //
CREATE PROCEDURE sp_listar_jugadores()
BEGIN
SELECT * FROM jugador;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_jugador //
CREATE PROCEDURE sp_actualizar_jugador(IN p_id INT, IN p_nombre VARCHAR(120), IN p_dorsal INT, IN p_pos VARCHAR(30), IN p_id_sel INT)
BEGIN
UPDATE jugador SET nombre = p_nombre, dorsal = p_dorsal, posicion = p_pos, id_seleccion = p_id_sel
WHERE id_jugador = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_jugador //
CREATE PROCEDURE sp_eliminar_jugador(IN p_id INT)
BEGIN
DELETE FROM jugador WHERE id_jugador = p_id;
END //

-- 3. ENTRENADOR
DROP PROCEDURE IF EXISTS sp_crear_entrenador //
CREATE PROCEDURE sp_crear_entrenador(IN p_nombre VARCHAR(120), IN p_rol VARCHAR(60), IN p_id_sel INT)
BEGIN
INSERT INTO entrenador(nombre, rol, id_seleccion) VALUES (p_nombre, p_rol, p_id_sel);
END //

DROP PROCEDURE IF EXISTS sp_listar_entrenadores //
CREATE PROCEDURE sp_listar_entrenadores()
BEGIN
SELECT * FROM entrenador;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_entrenador //
CREATE PROCEDURE sp_actualizar_entrenador(IN p_id INT, IN p_nombre VARCHAR(120), IN p_rol VARCHAR(60), IN p_id_sel INT)
BEGIN
UPDATE entrenador SET nombre = p_nombre, rol = p_rol, id_seleccion = p_id_sel WHERE id_entrenador = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_entrenador //
CREATE PROCEDURE sp_eliminar_entrenador(IN p_id INT)
BEGIN
DELETE FROM entrenador WHERE id_entrenador = p_id;
END //

-- 4. REPORTE MEDICO
DROP PROCEDURE IF EXISTS sp_crear_reporte_medico //
CREATE PROCEDURE sp_crear_reporte_medico(IN p_diag VARCHAR(200), IN p_dias INT, IN p_id_jug INT)
BEGIN
INSERT INTO reporte_medico(diagnostico, dias_baja, id_jugador) VALUES (p_diag, p_dias, p_id_jug);
END //

DROP PROCEDURE IF EXISTS sp_listar_reportes_medicos //
CREATE PROCEDURE sp_listar_reportes_medicos()
BEGIN
SELECT * FROM reporte_medico;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_reporte_medico //
CREATE PROCEDURE sp_actualizar_reporte_medico(IN p_id INT, IN p_diag VARCHAR(200), IN p_dias INT, IN p_id_jug INT)
BEGIN
UPDATE reporte_medico SET diagnostico = p_diag, dias_baja = p_dias, id_jugador = p_id_jug WHERE id_reporte = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_reporte_medico //
CREATE PROCEDURE sp_eliminar_reporte_medico(IN p_id INT)
BEGIN
DELETE FROM reporte_medico WHERE id_reporte = p_id;
END //

-- 5. GRUPO FASE
DROP PROCEDURE IF EXISTS sp_crear_fase //
CREATE PROCEDURE sp_crear_fase(IN p_nombre VARCHAR(60))
BEGIN
INSERT INTO grupo_fase(nombre_fase) VALUES (p_nombre);
END //

DROP PROCEDURE IF EXISTS sp_listar_fases //
CREATE PROCEDURE sp_listar_fases()
BEGIN
SELECT * FROM grupo_fase;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_fase //
CREATE PROCEDURE sp_actualizar_fase(IN p_id INT, IN p_nombre VARCHAR(60))
BEGIN
UPDATE grupo_fase SET nombre_fase = p_nombre WHERE id_fase = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_fase //
CREATE PROCEDURE sp_eliminar_fase(IN p_id INT)
BEGIN
DELETE FROM grupo_fase WHERE id_fase = p_id;
END //

-- 6. CIUDAD SEDE
DROP PROCEDURE IF EXISTS sp_crear_ciudad //
CREATE PROCEDURE sp_crear_ciudad(IN p_nombre VARCHAR(100), IN p_pais VARCHAR(80))
BEGIN
INSERT INTO ciudad_sede(nombre, pais) VALUES (p_nombre, p_pais);
END //

DROP PROCEDURE IF EXISTS sp_listar_ciudades //
CREATE PROCEDURE sp_listar_ciudades()
BEGIN
SELECT * FROM ciudad_sede;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_ciudad //
CREATE PROCEDURE sp_actualizar_ciudad(IN p_id INT, IN p_nombre VARCHAR(100), IN p_pais VARCHAR(80))
BEGIN
UPDATE ciudad_sede SET nombre = p_nombre, pais = p_pais WHERE id_ciudad = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_ciudad //
CREATE PROCEDURE sp_eliminar_ciudad(IN p_id INT)
BEGIN
DELETE FROM ciudad_sede WHERE id_ciudad = p_id;
END //

-- 7. ESTADIO
DROP PROCEDURE IF EXISTS sp_crear_estadio //
CREATE PROCEDURE sp_crear_estadio(IN p_nombre VARCHAR(120), IN p_cap INT, IN p_id_ciu INT)
BEGIN
INSERT INTO estadio(nombre, capacidad, id_ciudad) VALUES (p_nombre, p_cap, p_id_ciu);
END //

DROP PROCEDURE IF EXISTS sp_listar_estadios //
CREATE PROCEDURE sp_listar_estadios()
BEGIN
SELECT * FROM estadio;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_estadio //
CREATE PROCEDURE sp_actualizar_estadio(IN p_id INT, IN p_nombre VARCHAR(120), IN p_cap INT, IN p_id_ciu INT)
BEGIN
UPDATE estadio SET nombre = p_nombre, capacidad = p_cap, id_ciudad = p_id_ciu WHERE id_estadio = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_estadio //
CREATE PROCEDURE sp_eliminar_estadio(IN p_id INT)
BEGIN
DELETE FROM estadio WHERE id_estadio = p_id;
END //

-- 8. ARBITRO
DROP PROCEDURE IF EXISTS sp_crear_arbitro //
CREATE PROCEDURE sp_crear_arbitro(IN p_nombre VARCHAR(120), IN p_nac VARCHAR(80), IN p_cat VARCHAR(60))
BEGIN
INSERT INTO arbitro(nombre, nacionalidad, categoria) VALUES (p_nombre, p_nac, p_cat);
END //

DROP PROCEDURE IF EXISTS sp_listar_arbitros //
CREATE PROCEDURE sp_listar_arbitros()
BEGIN
SELECT * FROM arbitro;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_arbitro //
CREATE PROCEDURE sp_actualizar_arbitro(IN p_id INT, IN p_nombre VARCHAR(120), IN p_nac VARCHAR(80), IN p_cat VARCHAR(60))
BEGIN
UPDATE arbitro SET nombre = p_nombre, nacionalidad = p_nac, categoria = p_cat WHERE id_arbitro = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_arbitro //
CREATE PROCEDURE sp_eliminar_arbitro(IN p_id INT)
BEGIN
DELETE FROM arbitro WHERE id_arbitro = p_id;
END //

-- 9. PARTIDO
DROP PROCEDURE IF EXISTS sp_crear_partido //
CREATE PROCEDURE sp_crear_partido(
    IN p_fase INT, IN p_estadio INT, IN p_local INT, IN p_vis INT,
    IN p_gan INT, IN p_fecha DATETIME, IN p_res VARCHAR(50)
)
BEGIN
INSERT INTO partido(id_fase, id_estadio, id_seleccion_local, id_seleccion_visitante, id_seleccion_ganadora, fecha_hora, resultado)
VALUES (p_fase, p_estadio, p_local, p_vis, p_gan, p_fecha, p_res);
END //

DROP PROCEDURE IF EXISTS sp_listar_partidos //
CREATE PROCEDURE sp_listar_partidos()
BEGIN
SELECT * FROM partido;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_partido //
CREATE PROCEDURE sp_actualizar_partido(
    IN p_id INT, IN p_fase INT, IN p_estadio INT, IN p_local INT, IN p_vis INT,
    IN p_gan INT, IN p_fecha DATETIME, IN p_res VARCHAR(50)
)
BEGIN
UPDATE partido
SET id_fase = p_fase, id_estadio = p_estadio, id_seleccion_local = p_local,
    id_seleccion_visitante = p_vis, id_seleccion_ganadora = p_gan,
    fecha_hora = p_fecha, resultado = p_res
WHERE id_partido = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_partido //
CREATE PROCEDURE sp_eliminar_partido(IN p_id INT)
BEGIN
DELETE FROM partido WHERE id_partido = p_id;
END //

-- 10. PARTIDO_ARBITRO
DROP PROCEDURE IF EXISTS sp_crear_partido_arbitro //
CREATE PROCEDURE sp_crear_partido_arbitro(IN p_partido INT, IN p_arbitro INT, IN p_rol VARCHAR(60))
BEGIN
INSERT INTO partido_arbitro(id_partido, id_arbitro, rol_desempenado)
VALUES (p_partido, p_arbitro, p_rol);
END //

DROP PROCEDURE IF EXISTS sp_listar_partido_arbitro //
CREATE PROCEDURE sp_listar_partido_arbitro()
BEGIN
SELECT * FROM partido_arbitro;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_partido_arbitro //
CREATE PROCEDURE sp_actualizar_partido_arbitro(IN p_id INT, IN p_partido INT, IN p_arbitro INT, IN p_rol VARCHAR(60))
BEGIN
UPDATE partido_arbitro
SET id_partido = p_partido, id_arbitro = p_arbitro, rol_desempenado = p_rol
WHERE id_partido_arbitro = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_partido_arbitro //
CREATE PROCEDURE sp_eliminar_partido_arbitro(IN p_id INT)
BEGIN
DELETE FROM partido_arbitro WHERE id_partido_arbitro = p_id;
END //

-- 11. AFICIONADO
DROP PROCEDURE IF EXISTS sp_crear_aficionado //
CREATE PROCEDURE sp_crear_aficionado(IN p_nombre VARCHAR(120), IN p_pas VARCHAR(40), IN p_nac VARCHAR(80))
BEGIN
INSERT INTO aficionado(nombre, pasaporte, nacionalidad) VALUES (p_nombre, p_pas, p_nac);
END //

DROP PROCEDURE IF EXISTS sp_listar_aficionados //
CREATE PROCEDURE sp_listar_aficionados()
BEGIN
SELECT * FROM aficionado;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_aficionado //
CREATE PROCEDURE sp_actualizar_aficionado(IN p_id INT, IN p_nombre VARCHAR(120), IN p_pas VARCHAR(40), IN p_nac VARCHAR(80))
BEGIN
UPDATE aficionado SET nombre = p_nombre, pasaporte = p_pas, nacionalidad = p_nac WHERE id_aficionado = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_aficionado //
CREATE PROCEDURE sp_eliminar_aficionado(IN p_id INT)
BEGIN
DELETE FROM aficionado WHERE id_aficionado = p_id;
END //

-- 12. BOLETO
DROP PROCEDURE IF EXISTS sp_crear_boleto //
CREATE PROCEDURE sp_crear_boleto(IN p_asiento VARCHAR(20), IN p_zona VARCHAR(60), IN p_precio DECIMAL(10,2), IN p_partido INT, IN p_afic INT)
BEGIN
INSERT INTO boleto(asiento, zona, precio, id_partido, id_aficionado)
VALUES (p_asiento, p_zona, p_precio, p_partido, p_afic);
END //

DROP PROCEDURE IF EXISTS sp_listar_boletos //
CREATE PROCEDURE sp_listar_boletos()
BEGIN
SELECT * FROM boleto;
END //

DROP PROCEDURE IF EXISTS sp_actualizar_boleto //
CREATE PROCEDURE sp_actualizar_boleto(IN p_id INT, IN p_asiento VARCHAR(20), IN p_zona VARCHAR(60), IN p_precio DECIMAL(10,2), IN p_partido INT, IN p_afic INT)
BEGIN
UPDATE boleto
SET asiento = p_asiento, zona = p_zona, precio = p_precio, id_partido = p_partido, id_aficionado = p_afic
WHERE id_boleto = p_id;
END //

DROP PROCEDURE IF EXISTS sp_eliminar_boleto //
CREATE PROCEDURE sp_eliminar_boleto(IN p_id INT)
BEGIN
DELETE FROM boleto WHERE id_boleto = p_id;
END //

DELIMITER ;