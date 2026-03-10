package carlos.dc.evaluaciondocente.data.repositories;

import carlos.dc.evaluaciondocente.data.entities.Cuestionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuestionarioRepository extends JpaRepository<Cuestionario, Long> {
}
