package app.utl.proyecto_mundial_2026.controller;

import app.utl.proyecto_mundial_2026.dto.SeleccionDTO;
import app.utl.proyecto_mundial_2026.service.SeleccionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/selecciones")
public class SeleccionController {

    private final SeleccionService service;

    public SeleccionController(SeleccionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> crear(@RequestBody SeleccionDTO dto) {
        service.crear(dto);
        return ResponseEntity.ok("Selección registrada correctamente");
    }

    @GetMapping
    public List<Map<String, Object>> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizar(@PathVariable int id, @RequestBody SeleccionDTO dto) {
        service.actualizar(id, dto);
        return ResponseEntity.ok("Selección actualizada correctamente");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.ok("Selección eliminada correctamente");
    }
}
