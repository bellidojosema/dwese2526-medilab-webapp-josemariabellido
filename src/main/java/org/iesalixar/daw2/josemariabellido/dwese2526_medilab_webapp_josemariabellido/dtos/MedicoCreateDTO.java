package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicoCreateDTO {

    private Long idUsuario; // <-- SOLO para Thymeleaf

    @NotEmpty(message = "El nombre es obligatorio")
    @Size(max = 50)
    private String nombre;

    @NotEmpty(message = "Los apellidos son obligatorios")
    @Size(max = 100)
    private String apellidos;

    @NotEmpty(message = "El email es obligatorio")
    @Email(message = "Email no válido")
    @Size(max = 100)
    private String email;

    @NotEmpty(message = "La contraseña es obligatoria")
    @Size(max = 255)
    private String contrasena;

    @Size(max = 20)
    private String telefono;

    private Boolean activo = true;

    @NotEmpty(message = "El DNI es obligatorio")
    @Size(max = 20)
    private String dni;

    private LocalDate fechaNacimiento;

    @Size(max = 150)
    private String direccion;

    @Size(max = 50)
    private String localidad;

    @Size(max = 50)
    private String provincia;
}