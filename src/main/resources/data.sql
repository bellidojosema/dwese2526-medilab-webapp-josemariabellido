INSERT INTO medico (
    nombre, apellidos, email, contrasena, telefono, activo,
    dni, fecha_nacimiento, direccion, localidad, provincia
) VALUES
      (
          'Juan',
          'Pérez Gómez',
          'juan.perez@hospital.com',
          'hashed_pass_juan',
          '600123456',
          TRUE,
          '12345678A',
          '1980-05-12',
          'Calle Mayor 10',
          'Sevilla',
          'Sevilla'
      ),
      (
          'María',
          'López Fernández',
          'maria.lopez@hospital.com',
          'hashed_pass_maria',
          '611987654',
          TRUE,
          '87654321B',
          '1985-09-23',
          'Avenida Andalucía 25',
          'Dos Hermanas',
          'Sevilla'
      ),
      (
          'Carlos',
          'Ruiz Martín',
          'carlos.ruiz@hospital.com',
          'hashed_pass_carlos',
          '622555444',
          FALSE,
          '11223344C',
          '1975-01-30',
          'Calle Real 3',
          'Carmona',
          'Sevilla'
      );
INSERT INTO cita (
    codigo, fecha_hora, tipo_prueba, id_medico
) VALUES
      (
          'CITA-001',
          '2025-12-15 09:30:00',
          'Analítica de sangre',
          1
      ),
      (
          'CITA-002',
          '2025-12-15 11:00:00',
          'Radiografía',
          2
      ),
      (
          'CITA-003',
          '2025-12-16 10:15:00',
          'Resonancia magnética',
          1
      ),
      (
          'CITA-004',
          '2025-12-17 08:45:00',
          'Electrocardiograma',
          3
      );