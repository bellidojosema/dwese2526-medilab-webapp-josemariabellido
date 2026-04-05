package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PasswordResetRequestDTO {
    @NotBlank
    @Email
    private String email;
}

