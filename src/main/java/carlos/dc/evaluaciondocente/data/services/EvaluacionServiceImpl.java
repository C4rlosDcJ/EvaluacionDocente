package carlos.dc.evaluaciondocente.data.services;

import carlos.dc.evaluaciondocente.common.NotFoundElementException;
import carlos.dc.evaluaciondocente.data.dtos.EvaluacionDTO;
import carlos.dc.evaluaciondocente.data.entities.Cuestionario;
import carlos.dc.evaluaciondocente.data.entities.Docente;
import carlos.dc.evaluaciondocente.data.entities.Estudiante;
import carlos.dc.evaluaciondocente.data.entities.Evaluacion;
import carlos.dc.evaluaciondocente.data.mappers.EvaluacionMapper;
import carlos.dc.evaluaciondocente.data.repositories.CuestionarioRepository;
import carlos.dc.evaluaciondocente.data.repositories.DocenteRepository;
import carlos.dc.evaluaciondocente.data.repositories.EstudianteRepository;
import carlos.dc.evaluaciondocente.data.repositories.EvaluacionRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Log4j2
public class EvaluacionServiceImpl implements EvaluacionService {

    @Autowired
    private EvaluacionRepository evaluacionRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private DocenteRepository docenteRepository;

    @Autowired
    private CuestionarioRepository cuestionarioRepository;

    @Autowired
    private EvaluacionMapper evaluacionMapper;

    @Override
    public EvaluacionDTO save(EvaluacionDTO evaluacionDTO) {
        log.info("Creando nueva evaluación - Estudiante ID: {}, Docente ID: {}",
                evaluacionDTO.estudianteId(), evaluacionDTO.docenteId());

        Estudiante estudiante = estudianteRepository.findById(evaluacionDTO.estudianteId())
                .orElseThrow(() -> new NotFoundElementException(
                        "Estudiante no encontrado con id: " + evaluacionDTO.estudianteId()));

        Docente docente = docenteRepository.findById(evaluacionDTO.docenteId())
                .orElseThrow(() -> new NotFoundElementException(
                        "Docente no encontrado con id: " + evaluacionDTO.docenteId()));

        Cuestionario cuestionario = cuestionarioRepository.findById(evaluacionDTO.cuestionarioId())
                .orElseThrow(() -> new NotFoundElementException(
                        "Cuestionario no encontrado con id: " + evaluacionDTO.cuestionarioId()));

        Evaluacion evaluacion = new Evaluacion();
        evaluacion.setEstudiante(estudiante);
        evaluacion.setDocente(docente);
        evaluacion.setCuestionario(cuestionario);
        evaluacion.setPuntajePregunta1(evaluacionDTO.puntajePregunta1());
        evaluacion.setPuntajePregunta2(evaluacionDTO.puntajePregunta2());
        evaluacion.setPuntajePregunta3(evaluacionDTO.puntajePregunta3());
        evaluacion.setComentarioGeneral(evaluacionDTO.comentarioGeneral());
        // puntajeFinal y fechaEvaluacion se calculan en @PrePersist

        Evaluacion saved = evaluacionRepository.save(evaluacion);
        log.info("Evaluación creada con puntaje final: {}", saved.getPuntajeFinal());
        return evaluacionMapper.toDTO(saved);
    }

    @Override
    public Optional<EvaluacionDTO> findById(Long id) {
        log.info("Buscando evaluación con id: {}", id);
        return evaluacionRepository.findById(id).map(evaluacionMapper::toDTO);
    }

    @Override
    public List<EvaluacionDTO> findAll() {
        log.info("Obteniendo todas las evaluaciones");
        return evaluacionMapper.toDTOList(evaluacionRepository.findAll());
    }

    @Override
    public void deleteById(Long id) {
        log.info("Eliminando evaluación con id: {}", id);
        Evaluacion evaluacion = evaluacionRepository.findById(id)
                .orElseThrow(() -> new NotFoundElementException("Evaluación no encontrada con id: " + id));
        evaluacionRepository.delete(evaluacion);
    }

    @Override
    public List<EvaluacionDTO> findByEstudianteId(Long estudianteId) {
        log.info("Buscando evaluaciones por estudiante id: {}", estudianteId);
        return evaluacionMapper.toDTOList(evaluacionRepository.findByEstudianteId(estudianteId));
    }

    @Override
    public List<EvaluacionDTO> findByDocenteId(Long docenteId) {
        log.info("Buscando evaluaciones por docente id: {}", docenteId);
        return evaluacionMapper.toDTOList(evaluacionRepository.findByDocenteId(docenteId));
    }
}
