package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaUpdateDTO {
    private Long idCita;
    private String codigo;
    private LocalDateTime fechaHora;
    private String tipoPrueba;
    private Long medicoId; // Solo se necesita el ID del médico
}