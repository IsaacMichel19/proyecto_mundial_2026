package app.utl.proyecto_mundial_2026.controller;

import app.utl.proyecto_mundial_2026.dto.PartidoArbitroDTO;
import app.utl.proyecto_mundial_2026.service.PartidoArbitroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/partidos-arbitros")
public class PartidoArbitroController {

    private final PartidoArbitroService service;

    public PartidoArbitroController(PartidoArbitroService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> crear(@RequestBody PartidoArbitroDTO dto) {
        service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Asignación partido-árbitro creada correctamente"));
    }

    @GetMapping
    public ResponseEntity<List<PartidoArbitroDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> actualizar(@PathVariable int id, @RequestBody PartidoArbitroDTO dto) {
        service.actualizar(id, dto);
        return ResponseEntity.ok(Map.of("mensaje", "Asignación partido-árbitro actualizada correctamente"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.ok(Map.of("mensaje", "Asignación partido-árbitro eliminada correctamente"));
    }
}