package carlos.dc.evaluaciondocente.data.controllers;

import carlos.dc.evaluaciondocente.data.dtos.CuestionarioDTO;
import carlos.dc.evaluaciondocente.data.services.CuestionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/cuestionarios")
public class CuestionarioController {

    @Autowired
    private CuestionarioService cuestionarioService;

    @GetMapping("/all")
    public List<CuestionarioDTO> getAllCuestionarios() {
        return cuestionarioService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuestionarioDTO> getCuestionarioById(@PathVariable Long id) {
        return ResponseEntity.of(cuestionarioService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CuestionarioDTO> createCuestionario(@RequestBody CuestionarioDTO cuestionarioDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cuestionarioService.save(cuestionarioDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CuestionarioDTO> updateCuestionario(@RequestBody CuestionarioDTO cuestionarioDTO,
            @PathVariable Long id) {
        return ResponseEntity.ok(cuestionarioService.update(cuestionarioDTO, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCuestionario(@PathVariable Long id) {
        cuestionarioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
