package app.utl.proyecto_mundial_2026.controller;

import app.utl.proyecto_mundial_2026.dto.AficionadoDTO;
import app.utl.proyecto_mundial_2026.service.AficionadoService;
import org.springframework.http.HttpStatus;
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

@RestController
@RequestMapping("/api/aficionados")
public class AficionadoController {

    private final AficionadoService service;

    public AficionadoController(AficionadoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AficionadoDTO> crear(@RequestBody AficionadoDTO dto) {
        AficionadoDTO creado = service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping
    public ResponseEntity<List<AficionadoDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AficionadoDTO> actualizar(@PathVariable("id") Integer id, @RequestBody AficionadoDTO dto) {
        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}