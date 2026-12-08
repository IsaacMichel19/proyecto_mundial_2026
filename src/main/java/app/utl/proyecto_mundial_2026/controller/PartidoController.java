package app.utl.proyecto_mundial_2026.controller;

import app.utl.proyecto_mundial_2026.dto.PartidoDTO;
import app.utl.proyecto_mundial_2026.service.PartidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/partidos")
public class PartidoController {

    private final PartidoService service;

    public PartidoController(PartidoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> crear(@RequestBody PartidoDTO dto) {
        service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Partido creado correctamente"));
    }

    @GetMapping
    public ResponseEntity<List<PartidoDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> actualizar(@PathVariable int id, @RequestBody PartidoDTO dto) {
        service.actualizar(id, dto);
        return ResponseEntity.ok(Map.of("mensaje", "Partido actualizado correctamente"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.ok(Map.of("mensaje", "Partido eliminado correctamente"));
    }
}