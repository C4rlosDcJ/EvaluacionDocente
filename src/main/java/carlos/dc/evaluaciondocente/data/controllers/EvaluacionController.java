package carlos.dc.evaluaciondocente.data.controllers;

import carlos.dc.evaluaciondocente.data.dtos.EvaluacionDTO;
import carlos.dc.evaluaciondocente.data.services.EvaluacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/v1/evaluaciones")
public class EvaluacionController {

    @Autowired
    private EvaluacionService evaluacionService;

    @GetMapping("/all")
    public List<EvaluacionDTO> getAllEvaluaciones() {
        return evaluacionService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EvaluacionDTO> getEvaluacionById(@PathVariable Long id) {
        return ResponseEntity.of(evaluacionService.findById(id));
    }

    @PostMapping
    public ResponseEntity<EvaluacionDTO> createEvaluacion(@Valid @RequestBody EvaluacionDTO evaluacionDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(evaluacionService.save(evaluacionDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvaluacion(@PathVariable Long id) {
        evaluacionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/estudiante/{estudianteId}")
    public List<EvaluacionDTO> getEvaluacionesByEstudiante(@PathVariable Long estudianteId) {
        return evaluacionService.findByEstudianteId(estudianteId);
    }

    @GetMapping("/docente/{docenteId}")
    public List<EvaluacionDTO> getEvaluacionesByDocente(@PathVariable Long docenteId) {
        return evaluacionService.findByDocenteId(docenteId);
    }
}
