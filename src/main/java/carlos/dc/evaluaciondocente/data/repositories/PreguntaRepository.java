package carlos.dc.evaluaciondocente.data.repositories;

import carlos.dc.evaluaciondocente.data.entities.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PreguntaRepository extends JpaRepository<Pregunta, Long> {
}
