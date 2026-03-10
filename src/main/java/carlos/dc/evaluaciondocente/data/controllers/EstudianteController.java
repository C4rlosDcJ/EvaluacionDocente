package carlos.dc.evaluaciondocente.data.controllers;

import carlos.dc.evaluaciondocente.data.dtos.EstudianteDTO;
import carlos.dc.evaluaciondocente.data.services.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/v1/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping("/all")
    public List<EstudianteDTO> getAllEstudiantes() {
        return estudianteService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstudianteDTO> getEstudianteById(@PathVariable Long id) {
        return ResponseEntity.of(estudianteService.findById(id));
    }

    @PostMapping
    public ResponseEntity<EstudianteDTO> createEstudiante(@Valid @RequestBody EstudianteDTO estudianteDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estudianteService.save(estudianteDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstudianteDTO> updateEstudiante(@Valid @RequestBody EstudianteDTO estudianteDTO,
            @PathVariable Long id) {
        return ResponseEntity.ok(estudianteService.update(estudianteDTO, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstudiante(@PathVariable Long id) {
        estudianteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page")
    public ResponseEntity<Page<EstudianteDTO>> findAllEstudiantes(
            @RequestParam(defaultValue = "0", value = "page") Integer pageNumber,
            @RequestParam(defaultValue = "50", value = "size") Integer pageSize) {
        return ResponseEntity.ok(estudianteService.findAll(pageNumber, pageSize));
    }
}
