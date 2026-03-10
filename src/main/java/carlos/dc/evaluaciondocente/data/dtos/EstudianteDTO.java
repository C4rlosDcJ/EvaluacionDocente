package carlos.dc.evaluaciondocente.data.dtos;

public record EstudianteDTO(
        Long id,
        String nombre,
        String apellido,
        String matricula,
        String email) {
}
