package app.utl.proyecto_mundial_2026.controller;

import app.utl.proyecto_mundial_2026.dto.GrupoFaseDTO;
import app.utl.proyecto_mundial_2026.service.GrupoFaseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/grupos-fase")
public class GrupoFaseController {

    private final GrupoFaseService service;

    public GrupoFaseController(GrupoFaseService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> crear(@RequestBody GrupoFaseDTO dto) {
        service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Grupo/Fase creado correctamente"));
    }

    @GetMapping
    public ResponseEntity<List<GrupoFaseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> actualizar(@PathVariable int id, @RequestBody GrupoFaseDTO dto) {
        service.actualizar(id, dto);
        return ResponseEntity.ok(Map.of("mensaje", "Grupo/Fase actualizado correctamente"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.ok(Map.of("mensaje", "Grupo/Fase eliminado correctamente"));
    }
}