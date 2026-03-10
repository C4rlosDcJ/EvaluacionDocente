package carlos.dc.evaluaciondocente.data.repositories;

import carlos.dc.evaluaciondocente.data.entities.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {

    List<Evaluacion> findByEstudianteId(Long estudianteId);

    List<Evaluacion> findByDocenteId(Long docenteId);
}
