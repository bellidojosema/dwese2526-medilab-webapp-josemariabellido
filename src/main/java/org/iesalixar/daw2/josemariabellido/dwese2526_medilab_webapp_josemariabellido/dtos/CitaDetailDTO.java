package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;

import lombok.*;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaDetailDTO {

    private Long id;
    private String codigo;
    private LocalDateTime fechaHora;
    private String tipoPrueba;
    private Cita.EstadoCita estadoCita;
    private MedicoDTO medico;
}
