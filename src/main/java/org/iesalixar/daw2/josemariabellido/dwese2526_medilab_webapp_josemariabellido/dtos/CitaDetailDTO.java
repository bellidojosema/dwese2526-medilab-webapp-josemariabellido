package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaDetailDTO {
    private Long idCita;
    private String codigo;
    private LocalDateTime fechaHora;
    private String tipoPrueba;

    // Datos del médico
    private Long medicoId;
    private String medicoNombre;
    private String medicoApellidos;
}