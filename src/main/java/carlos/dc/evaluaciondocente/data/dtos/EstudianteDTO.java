package carlos.dc.evaluaciondocente.data.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EstudianteDTO(
                Long id,
                @NotBlank(message = "El nombre es obligatorio") @Size(max = 100) String nombre,
                @NotBlank(message = "El apellido es obligatorio") @Size(max = 100) String apellido,
                @NotBlank(message = "La matrícula es obligatoria") @Size(max = 20) String matricula,
                @Email(message = "El email debe ser válido") @NotBlank(message = "El email es obligatorio") @Size(max = 150) String email) {
}
