package app.utl.proyecto_mundial_2026.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public class TorneoRepository {

    private final JdbcTemplate jdbc;

    public TorneoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public boolean existeTorneo() {
        return jdbc.queryForObject(
                "SELECT COUNT(*) FROM torneo_control",
                Integer.class) > 0;
    }

    public boolean existeEstadio(int id) {
        return jdbc.queryForObject(
                "SELECT COUNT(*) FROM estadio WHERE id_estadio = ?",
                Integer.class, id) > 0;
    }

    public boolean existeSeleccion(int id) {
        return jdbc.queryForObject(
                "SELECT COUNT(*) FROM seleccion WHERE id_seleccion = ?",
                Integer.class, id) > 0;
    }

    public String nombreSeleccion(int id) {
        return jdbc.queryForObject(
                "SELECT nombre FROM seleccion WHERE id_seleccion = ?",
                String.class, id);
    }

    public void iniciar(int estadio) {
        jdbc.update("""
                INSERT INTO torneo_control
                (id_torneo, fase_actual, estado, id_estadio)
                VALUES (1, 1, 'EN CURSO', ?)
                """, estadio);
    }

    public void registrarSeleccion(int id) {
        jdbc.update(
                "INSERT INTO torneo_seleccion VALUES (?)", id);
    }

    public int crearFase(String nombre) {
        jdbc.update(
                "INSERT INTO grupo_fase(nombre_fase) VALUES (?)",
                nombre);

        return jdbc.queryForObject(
                "SELECT LAST_INSERT_ID()", Integer.class);
    }

    public void crearPartido(int fase, int estadio,
                             int local, int visitante,
                             int ronda, int orden) {

        jdbc.update("""
                INSERT INTO partido
                (id_fase, id_estadio, id_seleccion_local,
                id_seleccion_visitante, id_seleccion_ganadora,
                fecha_hora, resultado)
                VALUES (?, ?, ?, ?, NULL, NOW(), 'Pendiente')
                """, fase, estadio, local, visitante);

        int id = jdbc.queryForObject(
                "SELECT LAST_INSERT_ID()", Integer.class);

        jdbc.update("""
                INSERT INTO torneo_partido
                (id_partido, ronda, orden_partido, finalizado)
                VALUES (?, ?, ?, FALSE)
                """, id, ronda, orden);
    }

    public void cambiarEstado(int id, String estado) {
        jdbc.update("""
                UPDATE seleccion SET estado_torneo = ?
                WHERE id_seleccion = ?
                """, estado, id);
    }

    public Map<String, Object> control() {
        return jdbc.queryForMap("""
                SELECT * FROM torneo_control
                WHERE id_torneo = 1 FOR UPDATE
                """);
    }

    public List<Map<String, Object>> buscarPartido(int id) {
        return jdbc.queryForList("""
                SELECT p.*, t.ronda, t.finalizado
                FROM partido p
                JOIN torneo_partido t
                ON p.id_partido = t.id_partido
                WHERE p.id_partido = ?
                """, id);
    }

    public void guardarResultado(int id, int ganador,
                                 String resultado) {

        jdbc.update("""
                UPDATE partido
                SET resultado = ?, id_seleccion_ganadora = ?
                WHERE id_partido = ?
                """, resultado, ganador, id);

        jdbc.update("""
                UPDATE torneo_partido
                SET finalizado = TRUE
                WHERE id_partido = ?
                """, id);
    }

    public int pendientes(int ronda) {
        return jdbc.queryForObject("""
                SELECT COUNT(*) FROM torneo_partido
                WHERE ronda = ? AND finalizado = FALSE
                """, Integer.class, ronda);
    }

    public List<Integer> ganadores(int ronda) {
        return jdbc.queryForList("""
                SELECT p.id_seleccion_ganadora
                FROM partido p
                JOIN torneo_partido t
                ON p.id_partido = t.id_partido
                WHERE t.ronda = ? AND t.finalizado = TRUE
                ORDER BY t.orden_partido
                """, Integer.class, ronda);
    }

    public void avanzar(int ronda) {
        jdbc.update("""
                UPDATE torneo_control SET fase_actual = ?
                WHERE id_torneo = 1
                """, ronda);
    }

    public void finalizar(int campeon, int subcampeon) {
        jdbc.update("""
                UPDATE torneo_control
                SET estado = 'FINALIZADO',
                    id_campeon = ?, id_subcampeon = ?
                WHERE id_torneo = 1
                """, campeon, subcampeon);
    }

    public List<Map<String, Object>> partidos() {
        return jdbc.queryForList("""
                SELECT p.id_partido AS idPartido,
                       f.nombre_fase AS fase,
                       l.nombre AS local,
                       v.nombre AS visitante,
                       p.resultado,
                       g.nombre AS ganador,
                       t.finalizado
                FROM torneo_partido t
                JOIN partido p ON p.id_partido = t.id_partido
                JOIN grupo_fase f ON p.id_fase = f.id_fase
                JOIN seleccion l
                    ON p.id_seleccion_local = l.id_seleccion
                JOIN seleccion v
                    ON p.id_seleccion_visitante = v.id_seleccion
                LEFT JOIN seleccion g
                    ON p.id_seleccion_ganadora = g.id_seleccion
                ORDER BY t.ronda, t.orden_partido
                """);
    }

    public List<Map<String, Object>> selecciones() {
        return jdbc.queryForList("""
                SELECT s.id_seleccion, s.nombre, s.estado_torneo
                FROM seleccion s
                JOIN torneo_seleccion t
                ON s.id_seleccion = t.id_seleccion
                ORDER BY s.nombre
                """);
    }

    public List<Map<String, Object>> eliminados() {
        return jdbc.queryForList("""
                SELECT s.id_seleccion, s.nombre, s.estado_torneo
                FROM seleccion s
                JOIN torneo_seleccion t
                ON s.id_seleccion = t.id_seleccion
                WHERE s.estado_torneo LIKE 'Eliminado%'
                """);
    }

    public List<Map<String, Object>> clasificados() {
        return jdbc.queryForList("""
                SELECT s.id_seleccion, s.nombre, s.estado_torneo
                FROM seleccion s
                JOIN torneo_seleccion t
                ON s.id_seleccion = t.id_seleccion
                WHERE s.estado_torneo LIKE 'Clasificado%'
                """);
    }

    public List<Map<String, Object>> campeon() {
        return jdbc.queryForList("""
                SELECT c.nombre AS campeon,
                       s.nombre AS subcampeon,
                       t.estado
                FROM torneo_control t
                JOIN seleccion c
                    ON t.id_campeon = c.id_seleccion
                JOIN seleccion s
                    ON t.id_subcampeon = s.id_seleccion
                WHERE t.estado = 'FINALIZADO'
                """);
    }
}