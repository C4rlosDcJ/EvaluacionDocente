package carlos.dc.evaluaciondocente.data.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DocenteDTO(
                Long id,
                @NotBlank(message = "El nombre es obligatorio") @Size(max = 100) String nombre,
                @NotBlank(message = "El apellido es obligatorio") @Size(max = 100) String apellido,
                @NotBlank(message = "El número de empleado es obligatorio") @Size(max = 20) String numeroEmpleado,
                @NotBlank(message = "La materia es obligatoria") @Size(max = 100) String materia) {
}
