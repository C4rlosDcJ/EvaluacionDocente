package carlos.dc.evaluaciondocente.data.dtos;

public record DocenteDTO(
        Long id,
        String nombre,
        String apellido,
        String numeroEmpleado,
        String materia) {
}
