package app.utl.proyecto_mundial_2026.controller;

import app.utl.proyecto_mundial_2026.dto.CiudadSedeDTO;
import app.utl.proyecto_mundial_2026.service.CiudadSedeService;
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
@RequestMapping("/api/ciudades-sede")
public class CiudadSedeController {

    private final CiudadSedeService service;

    public CiudadSedeController(CiudadSedeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CiudadSedeDTO> crear(@RequestBody CiudadSedeDTO dto) {
        CiudadSedeDTO creada = service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping
    public ResponseEntity<List<CiudadSedeDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CiudadSedeDTO> actualizar(@PathVariable("id") Integer id, @RequestBody CiudadSedeDTO dto) {
        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}