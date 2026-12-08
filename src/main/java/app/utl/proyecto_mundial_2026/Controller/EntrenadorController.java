package app.utl.proyecto_mundial_2026.Controller;

import app.utl.proyecto_mundial_2026.DTO.EntrenadorDTO;
import app.utl.proyecto_mundial_2026.Service.EntrenadorService;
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
@RequestMapping("/api/entrenadores")
public class EntrenadorController {

    private final EntrenadorService service;

    public EntrenadorController(EntrenadorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> crear(@RequestBody EntrenadorDTO dto) {
        service.crear(dto);
        return ResponseEntity.ok("Entrenador registrado correctamente");
    }

    @GetMapping
    public List<Map<String, Object>> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizar(@PathVariable int id, @RequestBody EntrenadorDTO dto) {
        service.actualizar(id, dto);
        return ResponseEntity.ok("Entrenador actualizado correctamente");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.ok("Entrenador eliminado correctamente");
    }
}
