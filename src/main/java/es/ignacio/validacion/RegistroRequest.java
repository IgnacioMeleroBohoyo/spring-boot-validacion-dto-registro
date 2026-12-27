package es.ignacio.validacion;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@ContrasenasCoinciden
public record RegistroRequest(
        @NotBlank(message = "el nombre es obligatorio")
        @Size(min = 2, max = 60, message = "el nombre debe tener entre 2 y 60 caracteres")
        String nombre,

        @NotBlank(message = "el email es obligatorio")
        @Email(message = "el email no tiene un formato válido")
        String email,

        @NotBlank(message = "el DNI es obligatorio")
        @DniValido
        String dni,

        @Pattern(regexp = "\\d{9}", message = "el teléfono debe tener 9 dígitos")
        String telefono,

        @NotNull(message = "la fecha de nacimiento es obligatoria")
        @Past(message = "la fecha de nacimiento debe ser pasada")
        LocalDate fechaNacimiento,

        @NotBlank(message = "la contraseña es obligatoria")
        @Size(min = 8, message = "la contraseña debe tener al menos 8 caracteres")
        String contrasena,

        @NotBlank(message = "repite la contraseña")
        String repetirContrasena) {
}
