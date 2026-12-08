package app.utl.proyecto_mundial_2026.controller;

import app.utl.proyecto_mundial_2026.dto.ArbitroDTO;
import app.utl.proyecto_mundial_2026.service.ArbitroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/arbitros")
public class ArbitroController {

    private final ArbitroService service;

    public ArbitroController(ArbitroService service) {
        this.service = service;
    }

    // CREAR
    @PostMapping
    public ResponseEntity<Map<String, String>> crear(
            @RequestBody ArbitroDTO dto) {

        service.crear(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "mensaje",
                        "Árbitro creado correctamente"
                ));
    }

    // LISTAR
    @GetMapping
    public ResponseEntity<List<ArbitroDTO>> listar() {

        return ResponseEntity.ok(service.listar());
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> actualizar(
            @PathVariable int id,
            @RequestBody ArbitroDTO dto) {

        service.actualizar(id, dto);

        return ResponseEntity.ok(
                Map.of(
                        "mensaje",
                        "Árbitro actualizado correctamente"
                )
        );
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(
            @PathVariable int id) {

        service.eliminar(id);

        return ResponseEntity.ok(
                Map.of(
                        "mensaje",
                        "Árbitro eliminado correctamente"
                )
        );
    }
}