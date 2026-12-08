package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.InicioTorneoDTO;
import app.utl.proyecto_mundial_2026.dto.ResultadoPartidoDTO;
import app.utl.proyecto_mundial_2026.repository.TorneoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class TorneoService {

    private final TorneoRepository repository;

    public TorneoService(TorneoRepository repository) {
        this.repository = repository;
    }

    private String nombreFase(int ronda) {
        return switch (ronda) {
            case 1 -> "Dieciseisavos de final";
            case 2 -> "Octavos de final";
            case 3 -> "Cuartos de final";
            case 4 -> "Semifinales";
            case 5 -> "Final";
            default -> throw new IllegalArgumentException(
                    "Fase incorrecta.");
        };
    }

    @Transactional
    public Map<String, Object> iniciar(InicioTorneoDTO dto) {

        if (repository.existeTorneo()) {
            throw new IllegalArgumentException(
                    "Ya existe un torneo registrado.");
        }

        if (dto == null || dto.getIdEstadio() == null
                || dto.getIdEstadio() <= 0
                || !repository.existeEstadio(dto.getIdEstadio())) {

            throw new IllegalArgumentException(
                    "El estadio no existe o es incorrecto.");
        }

        List<Integer> equipos = dto.getSelecciones();

        if (equipos == null || equipos.size() != 32) {
            throw new IllegalArgumentException(
                    "Debes registrar exactamente 32 selecciones.");
        }

        if (new HashSet<>(equipos).size() != 32) {
            throw new IllegalArgumentException(
                    "No se permiten selecciones repetidas.");
        }

        Set<String> nombres = new HashSet<>();

        for (Integer id : equipos) {

            if (id == null || id <= 0
                    || !repository.existeSeleccion(id)) {

                throw new IllegalArgumentException(
                        "La selección con ID " + id + " no existe.");
            }

            String nombre = repository.nombreSeleccion(id)
                    .trim().toLowerCase(Locale.ROOT);

            if (!nombres.add(nombre)) {
                throw new IllegalArgumentException(
                        "No se permiten nombres de selecciones repetidos.");
            }
        }

        repository.iniciar(dto.getIdEstadio());

        for (Integer id : equipos) {
            repository.registrarSeleccion(id);

            repository.cambiarEstado(
                    id, "Clasificado a Dieciseisavos de final");
        }

        generarFase(equipos, 1, dto.getIdEstadio());

        return Map.of(
                "mensaje", "Torneo iniciado correctamente",
                "fase", nombreFase(1),
                "selecciones", 32,
                "partidosGenerados", 16
        );
    }

    private void generarFase(List<Integer> equipos,
                             int ronda, int estadio) {

        int fase = repository.crearFase(nombreFase(ronda));

        int orden = 1;

        for (int i = 0; i < equipos.size(); i += 2) {

            repository.crearPartido(
                    fase,
                    estadio,
                    equipos.get(i),
                    equipos.get(i + 1),
                    ronda,
                    orden++
            );
        }
    }

    private void validarGoles(Integer goles) {

        if (goles == null || goles < 0 || goles > 99) {
            throw new IllegalArgumentException(
                    "Los goles deben estar entre 0 y 99.");
        }
    }

    @Transactional
    public Map<String, Object> resultado(
            int idPartido, ResultadoPartidoDTO dto) {

        if (idPartido <= 0 || dto == null) {
            throw new IllegalArgumentException(
                    "Los datos del partido son incorrectos.");
        }

        if (!repository.existeTorneo()) {
            throw new IllegalArgumentException(
                    "Primero debes iniciar el torneo.");
        }

        Map<String, Object> control = repository.control();

        if ("FINALIZADO".equals(control.get("estado"))) {
            throw new IllegalArgumentException(
                    "El torneo ya finalizó.");
        }

        List<Map<String, Object>> encontrados =
                repository.buscarPartido(idPartido);

        if (encontrados.isEmpty()) {
            throw new IllegalArgumentException(
                    "El partido no existe en el torneo.");
        }

        Map<String, Object> partido = encontrados.get(0);

        Object terminado = partido.get("finalizado");

        if (Boolean.TRUE.equals(terminado)
                || "1".equals(String.valueOf(terminado))) {

            throw new IllegalArgumentException(
                    "El partido ya tiene un resultado registrado.");
        }

        int ronda = ((Number) partido.get("ronda")).intValue();

        int faseActual = ((Number)
                control.get("fase_actual")).intValue();

        if (ronda != faseActual) {
            throw new IllegalArgumentException(
                    "El partido no pertenece a la fase actual.");
        }

        validarGoles(dto.getGolesLocal());
        validarGoles(dto.getGolesVisitante());

        int gl = dto.getGolesLocal();
        int gv = dto.getGolesVisitante();

        int local = ((Number)
                partido.get("id_seleccion_local")).intValue();

        int visitante = ((Number)
                partido.get("id_seleccion_visitante")).intValue();

        int ganador;
        int perdedor;

        String marcador = gl + "-" + gv;

        if (gl == gv) {

            validarGoles(dto.getPenalesLocal());
            validarGoles(dto.getPenalesVisitante());

            int pl = dto.getPenalesLocal();
            int pv = dto.getPenalesVisitante();

            if (pl == pv) {
                throw new IllegalArgumentException(
                        "Los penales deben determinar un ganador.");
            }

            ganador = pl > pv ? local : visitante;

            marcador += " (Penales " + pl + "-" + pv + ")";

        } else {

            if (dto.getPenalesLocal() != null
                    || dto.getPenalesVisitante() != null) {

                throw new IllegalArgumentException(
                        "Solo se permiten penales si existe empate.");
            }

            ganador = gl > gv ? local : visitante;
        }

        perdedor = ganador == local ? visitante : local;

        repository.guardarResultado(
                idPartido, ganador, marcador);

        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("fase", nombreFase(ronda));
        respuesta.put("local", repository.nombreSeleccion(local));
        respuesta.put("visitante",
                repository.nombreSeleccion(visitante));
        respuesta.put("resultado", marcador);
        respuesta.put("ganador",
                repository.nombreSeleccion(ganador));

        if (ronda == 5) {

            repository.cambiarEstado(ganador, "Campeon");
            repository.cambiarEstado(perdedor, "Subcampeon");

            repository.finalizar(ganador, perdedor);

            respuesta.put("campeon",
                    repository.nombreSeleccion(ganador));

            respuesta.put("subcampeon",
                    repository.nombreSeleccion(perdedor));

            respuesta.put("estadoTorneo", "FINALIZADO");

            return respuesta;
        }

        repository.cambiarEstado(
                ganador, "Clasificado a " + nombreFase(ronda + 1));

        repository.cambiarEstado(
                perdedor, "Eliminado en " + nombreFase(ronda));

        respuesta.put("eliminado",
                repository.nombreSeleccion(perdedor));

        respuesta.put("siguienteFase", nombreFase(ronda + 1));

        int pendientes = repository.pendientes(ronda);

        respuesta.put("partidosPendientes", pendientes);

        if (pendientes == 0) {

            List<Integer> clasificados =
                    repository.ganadores(ronda);

            int estadio = ((Number)
                    control.get("id_estadio")).intValue();

            generarFase(clasificados, ronda + 1, estadio);

            repository.avanzar(ronda + 1);

            respuesta.put("mensaje",
                    "Siguiente fase generada correctamente");

            respuesta.put("partidosGenerados",
                    clasificados.size() / 2);

        } else {

            respuesta.put("mensaje",
                    "Resultado registrado correctamente");
        }

        return respuesta;
    }

    public List<Map<String, Object>> partidos() {
        return repository.partidos();
    }

    public List<Map<String, Object>> selecciones() {
        return repository.selecciones();
    }

    public List<Map<String, Object>> eliminados() {
        return repository.eliminados();
    }

    public List<Map<String, Object>> clasificados() {
        return repository.clasificados();
    }

    public Object campeon() {

        List<Map<String, Object>> datos = repository.campeon();

        if (datos.isEmpty()) {
            return Map.of(
                    "mensaje", "Todavía no hay campeón.");
        }

        return datos.get(0);
    }

    public Map<String, List<Map<String, Object>>> fases() {

        Map<String, List<Map<String, Object>>> fases =
                new LinkedHashMap<>();

        for (Map<String, Object> partido : repository.partidos()) {

            String fase = String.valueOf(partido.get("fase"));

            fases.computeIfAbsent(
                    fase, clave -> new ArrayList<>()
            ).add(partido);
        }

        return fases;
    }
}