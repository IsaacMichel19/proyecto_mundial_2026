package app.utl.proyecto_mundial_2026.controller;

import app.utl.proyecto_mundial_2026.dto.InicioTorneoDTO;
import app.utl.proyecto_mundial_2026.dto.ResultadoPartidoDTO;
import app.utl.proyecto_mundial_2026.service.TorneoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/torneo")
public class TorneoController {

    private final TorneoService service;

    public TorneoController(TorneoService service) {
        this.service = service;
    }

    @PostMapping("/iniciar")
    public ResponseEntity<?> iniciar(
            @RequestBody InicioTorneoDTO dto) {

        return ResponseEntity.status(201)
                .body(service.iniciar(dto));
    }

    @PostMapping("/partidos/{id}/resultado")
    public ResponseEntity<?> resultado(
            @PathVariable int id,
            @RequestBody ResultadoPartidoDTO dto) {

        return ResponseEntity.ok(
                service.resultado(id, dto));
    }

    @GetMapping("/partidos")
    public ResponseEntity<?> partidos() {
        return ResponseEntity.ok(service.partidos());
    }

    @GetMapping("/fases")
    public ResponseEntity<?> fases() {
        return ResponseEntity.ok(service.fases());
    }

    @GetMapping("/selecciones")
    public ResponseEntity<?> selecciones() {
        return ResponseEntity.ok(service.selecciones());
    }

    @GetMapping("/clasificados")
    public ResponseEntity<?> clasificados() {
        return ResponseEntity.ok(service.clasificados());
    }

    @GetMapping("/eliminados")
    public ResponseEntity<?> eliminados() {
        return ResponseEntity.ok(service.eliminados());
    }

    @GetMapping("/campeon")
    public ResponseEntity<?> campeon() {
        return ResponseEntity.ok(service.campeon());
    }
}