package carlos.dc.evaluaciondocente.data.controllers;

import carlos.dc.evaluaciondocente.data.dtos.DocenteDTO;
import carlos.dc.evaluaciondocente.data.services.DocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/v1/docentes")
public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    @GetMapping("/all")
    public List<DocenteDTO> getAllDocentes() {
        return docenteService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocenteDTO> getDocenteById(@PathVariable Long id) {
        return ResponseEntity.of(docenteService.findById(id));
    }

    @PostMapping
    public ResponseEntity<DocenteDTO> createDocente(@Valid @RequestBody DocenteDTO docenteDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(docenteService.save(docenteDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocenteDTO> updateDocente(@Valid @RequestBody DocenteDTO docenteDTO, @PathVariable Long id) {
        return ResponseEntity.ok(docenteService.update(docenteDTO, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocente(@PathVariable Long id) {
        docenteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page")
    public ResponseEntity<Page<DocenteDTO>> findAllDocentes(
            @RequestParam(defaultValue = "0", value = "page") Integer pageNumber,
            @RequestParam(defaultValue = "50", value = "size") Integer pageSize) {
        return ResponseEntity.ok(docenteService.findAll(pageNumber, pageSize));
    }
}
