-- 1. LIMPIEZA DE TABLAS
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE user_roles;
TRUNCATE TABLE users;
TRUNCATE TABLE roles;
TRUNCATE TABLE cita;
TRUNCATE TABLE medico;
SET FOREIGN_KEY_CHECKS = 1;

-- 2. ROLES
INSERT IGNORE INTO roles (id, name, display_name, description) VALUES
(1, 'ROLE_ADMIN', 'Administrator', 'Acceso total'),
(2, 'ROLE_USER', 'User', 'Usuario estándar'),
(3, 'ROLE_MANAGER', 'Manager', 'Gestor');

-- 3. USUARIOS
INSERT IGNORE INTO users (
    id, email, password_hash, active, account_non_locked,
    last_password_change, password_expires_at, failed_login_attempts,
    email_verified, must_change_password
) VALUES
(1, 'admin@app.local', 'admin123', TRUE, TRUE, NOW(), DATE_ADD(NOW(), INTERVAL 3 MONTH), 0, TRUE, FALSE),
(2, 'user@app.local',  'user123',  TRUE, TRUE, NOW(), DATE_ADD(NOW(), INTERVAL 3 MONTH), 0, TRUE, FALSE),
(3, 'manager@app.local', 'mgr123', TRUE, TRUE, NOW(), DATE_ADD(NOW(), INTERVAL 3 MONTH), 0, TRUE, FALSE),
(4, 'alvaro@test.com', 'admin123', TRUE, TRUE, NOW(), DATE_ADD(NOW(), INTERVAL 3 MONTH), 0, TRUE, FALSE);

-- INSERT separado para tu usuario de GitHub (usando el nombre que envía Git)
INSERT IGNORE INTO users (id, email, password_hash, active, account_non_locked, email_verified, must_change_password)
VALUES (50, 'bellidojosema', 'none', TRUE, TRUE, TRUE, FALSE);

-- 4. RELACIÓN USUARIO-ROL
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES
(1, 1), (1, 2),
(2, 2),
(3, 3),
(4, 1),
(50, 1); -- Te damos rol de ADMIN a tu cuenta de GitHub (ID 50)

-- 5. MÉDICOS
INSERT IGNORE INTO medico (nombre, apellidos, email, contrasena, telefono, activo, dni, fecha_nacimiento, direccion, localidad, provincia)
VALUES
('Juan', 'Pérez García', 'juan.perez@example.com', '1234abcd', '600123456', TRUE, '12345678A', '1980-05-12', 'Calle Mayor 1', 'Sevilla', 'Sevilla'),
('Ana', 'López Martínez', 'ana.lopez@example.com', 'abcd1234', '600654321', TRUE, '87654321B', '1990-10-20', 'Avenida de la Constitución 10', 'Sevilla', 'Sevilla');

-- 6. CITAS
INSERT IGNORE INTO cita (codigo, fecha_hora, tipo_prueba, estado, id_medico)
VALUES
('CITA-001', NOW(), 'Revisión general', 'PENDIENTE', 1),
('CITA-002', NOW(), 'Prueba eléctrica', 'ACEPTADA', 2);