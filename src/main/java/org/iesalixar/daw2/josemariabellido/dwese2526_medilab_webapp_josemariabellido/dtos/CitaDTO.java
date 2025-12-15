package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaDTO {
    private Long idCita;
    private String codigo;
    private String tipoPrueba;
    private LocalDateTime fechaHora; // Usamos LocalDateTime
    private Long medicoId;
    private String medicoNombreCompleto; // "Nombre Apellidos"
}