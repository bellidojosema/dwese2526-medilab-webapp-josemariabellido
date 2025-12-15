USE medilab-webapp;


DROP TABLE IF EXISTS cita;
DROP TABLE IF EXISTS medico;

CREATE TABLE medico (
                        id_usuario INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(50) NOT NULL,
                        apellidos VARCHAR(100) NOT NULL,
                        email VARCHAR(100) NOT NULL UNIQUE,
                        contrasena VARCHAR(255) NOT NULL,
                        telefono VARCHAR(20),
                        activo BOOLEAN DEFAULT TRUE,
                        dni VARCHAR(20) NOT NULL UNIQUE,
                        fecha_nacimiento DATE,
                        direccion VARCHAR(150),
                        localidad VARCHAR(50),
                        provincia VARCHAR(50)
);

CREATE TABLE cita (
                      id_cita INT AUTO_INCREMENT PRIMARY KEY,
                      codigo VARCHAR(50) NOT NULL,
                      fecha_hora DATETIME NOT NULL,
                      tipo_prueba VARCHAR(50) NOT NULL,
                      id_medico INT NOT NULL,
                      CONSTRAINT fk_cita_medico
                          FOREIGN KEY (id_medico) REFERENCES medico(id_usuario)
);