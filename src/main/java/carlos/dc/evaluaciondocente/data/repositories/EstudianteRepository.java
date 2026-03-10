package carlos.dc.evaluaciondocente.data.repositories;

import carlos.dc.evaluaciondocente.data.entities.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
}
