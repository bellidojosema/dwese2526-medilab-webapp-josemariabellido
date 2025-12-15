package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicoDetailDTO {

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
    private List<Cita> citas;
}
