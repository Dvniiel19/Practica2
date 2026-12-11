package practica.demo_crud.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record ClienteRequest(
        @NotBlank(message = "El rut es obligatorio")
        @Pattern(regexp = "^[0-9]{7,8}-[0-9kK]$",
                message = "El rut debe tener el formato 12345678-9")
                String rut,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
        String nombre,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email no es valido")
        @Size(max = 150, message = "El email no puede tener más de 150 caracteres")
        String email,
        @NotNull(message = "La fecha de nacimiento es obligatoria")
        @Past(message = "La fecha de nacimiento debe ser en el pasado")
        LocalDate fechaNacimiento
) {
}
