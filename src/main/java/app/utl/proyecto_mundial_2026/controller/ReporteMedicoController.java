package app.utl.proyecto_mundial_2026.controller;

import app.utl.proyecto_mundial_2026.dto.ReporteMedicoDTO;
import app.utl.proyecto_mundial_2026.service.ReporteMedicoService;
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
@RequestMapping("/api/reportes-medicos")
public class ReporteMedicoController {

    private final ReporteMedicoService service;

    public ReporteMedicoController(ReporteMedicoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> crear(@RequestBody ReporteMedicoDTO dto) {
        service.crear(dto);
        return ResponseEntity.ok("Reporte médico registrado correctamente");
    }

    @GetMapping
    public List<Map<String, Object>> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizar(@PathVariable int id, @RequestBody ReporteMedicoDTO dto) {
        service.actualizar(id, dto);
        return ResponseEntity.ok("Reporte médico actualizado correctamente");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.ok("Reporte médico eliminado correctamente");
    }
}