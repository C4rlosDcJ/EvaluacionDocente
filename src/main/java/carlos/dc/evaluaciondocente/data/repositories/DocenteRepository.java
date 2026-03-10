package carlos.dc.evaluaciondocente.data.repositories;

import carlos.dc.evaluaciondocente.data.entities.Docente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocenteRepository extends JpaRepository<Docente, Long> {
}
