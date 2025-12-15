package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicoDTO {

    private Long idUsuario;
    private String nombre;
    private String apellidos;
    private String email;
    private String telefono;
    private Boolean activo;
    private String dni;
    private LocalDate fechaNacimiento;
    private String direccion;
    private String localidad;
    private String provincia;
}

