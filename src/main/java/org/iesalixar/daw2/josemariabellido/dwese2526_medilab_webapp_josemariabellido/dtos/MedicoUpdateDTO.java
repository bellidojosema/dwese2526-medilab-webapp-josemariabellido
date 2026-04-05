package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;

import jakarta.validation.constraints.*;
import lombok.*;

/**
 * DTO para actualizar medicos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicoUpdateDTO {

    @NotNull(message = "{msg.medico.id.notEmpty}")
    private Long id;

    @NotBlank(message = "{msg.medico.nombre.notEmpty}")
    @Size(max = 100, message = "{msg.medico.nombre.size}")
    private String nombre;

    @NotBlank(message = "{msg.medico.apellidos.notEmpty}")
    @Size(max = 150, message = "{msg.medico.apellidos.size}")
    private String apellidos;

    @NotBlank(message = "{msg.medico.email.notEmpty}")
    @Email(message = "{msg.medico.email.valid}")
    @Size(max = 150, message = "{msg.medico.email.size}")
    private String email;

    @NotBlank(message = "{msg.medico.contrasena.notEmpty}")
    @Size(max = 255, message = "{msg.medico.contrasena.size}")
    private String contrasena;

    @NotBlank(message = "{msg.medico.telefono.notEmpty}")
    @Size(max = 20, message = "{msg.medico.telefono.size}")
    private String telefono;

    private boolean activo;

    @NotBlank(message = "{msg.medico.dni.notEmpty}")
    @Size(max = 20, message = "{msg.medico.dni.size}")
    private String dni;

    @NotBlank(message = "{msg.medico.fechaNacimiento.notEmpty}")
    private String fechaNacimiento;

    @NotBlank(message = "{msg.medico.direccion.notEmpty}")
    @Size(max = 255, message = "{msg.medico.direccion.size}")
    private String direccion;

    @NotBlank(message = "{msg.medico.localidad.notEmpty}")
    @Size(max = 100, message = "{msg.medico.localidad.size}")
    private String localidad;

    @NotBlank(message = "{msg.medico.provincia.notEmpty}")
    @Size(max = 100, message = "{msg.medico.provincia.size}")
    private String provincia;
}
