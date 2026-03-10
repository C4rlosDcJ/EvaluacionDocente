package carlos.dc.evaluaciondocente.data.services;

import carlos.dc.evaluaciondocente.data.dtos.EvaluacionDTO;

import java.util.List;
import java.util.Optional;

public interface EvaluacionService {

    EvaluacionDTO save(EvaluacionDTO evaluacionDTO);

    Optional<EvaluacionDTO> findById(Long id);

    List<EvaluacionDTO> findAll();

    void deleteById(Long id);

    List<EvaluacionDTO> findByEstudianteId(Long estudianteId);

    List<EvaluacionDTO> findByDocenteId(Long docenteId);
}
