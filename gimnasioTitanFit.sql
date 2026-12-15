CREATE DATABASE gimnasio_titanfit;
USE gimnasio_titanfit;

CREATE TABLE usuario (
    idsocio INT PRIMARY KEY AUTO_INCREMENT,
    user VARCHAR(50) NOT NULL,
    contrasena VARCHAR(50) NOT NULL
);

CREATE TABLE socio (
    rut VARCHAR(15) PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono VARCHAR(15) NOT NULL
);

CREATE TABLE membresia (
    codigo VARCHAR(10) PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL,
    duracion_meses INT NOT NULL,
    estado VARCHAR(30) NOT NULL,
    rut_socio VARCHAR(15) NOT NULL,
    acceso_musculacion VARCHAR(10),
    horario_permitido VARCHAR(20),
    clases_grupales INT,
    entrenador_personal VARCHAR(10),
    sesiones_nutricion INT,
    zona_recuperacion VARCHAR(20),
    FOREIGN KEY (rut_socio) REFERENCES socio(rut)
);


INSERT INTO usuario(user, contrasena) VALUES('abrahan', 'volei');
INSERT INTO usuario(user, contrasena) VALUES('lucas', '1234');

INSERT INTO socio(rut, nombre_completo, telefono) VALUES('12345678-9', 'Carlos Perez', '912345678');

INSERT INTO membresia(codigo, tipo, duracion_meses, estado, rut_socio, acceso_musculacion, horario_permitido, clases_grupales, entrenador_personal, sesiones_nutricion, zona_recuperacion)
VALUES('MEM-001', 'Basica', 3, 'Pendiente Pago', '12345678-9', 'Si', 'Completo', 0, 'No', 0, '');
