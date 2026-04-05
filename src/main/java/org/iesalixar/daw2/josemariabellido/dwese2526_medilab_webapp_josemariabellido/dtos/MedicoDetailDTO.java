package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;

import lombok.*;
import java.util.List;

/**
 * DTO de detalle completo para medicos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicoDetailDTO {

    private Long id;
    private String nombre;
    private String apellidos;
    private String email;
    private String telefono;
    private boolean activo;

    private String dni;
    private String fechaNacimiento;
    private String direccion;
    private String localidad;
    private String provincia;
    private List<CitaDTO> citas;
}
