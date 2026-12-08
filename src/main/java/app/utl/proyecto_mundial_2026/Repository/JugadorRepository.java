package app.utl.proyecto_mundial_2026.Repository;

import app.utl.proyecto_mundial_2026.Entities.JugadorEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class JugadorRepository {

    private final JdbcTemplate jdbcTemplate;

    public JugadorRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void crear(JugadorEntity entity) {
        jdbcTemplate.update(
                "CALL sp_crear_jugador(?, ?, ?, ?)",
                entity.getNombre(),
                entity.getDorsal(),
                entity.getPosicion(),
                entity.getIdSeleccion()
        );
    }

    public List<Map<String, Object>> listar() {
        return jdbcTemplate.queryForList(
                "CALL sp_listar_jugadores()"
        );
    }

    public void actualizar(JugadorEntity entity) {
        jdbcTemplate.update(
                "CALL sp_actualizar_jugador(?, ?, ?, ?, ?)",
                entity.getIdJugador(),
                entity.getNombre(),
                entity.getDorsal(),
                entity.getPosicion(),
                entity.getIdSeleccion()
        );
    }

    public void eliminar(int idJugador) {
        jdbcTemplate.update(
                "CALL sp_eliminar_jugador(?)",
                idJugador
        );
    }

    // Comprueba si existe un jugador.
    public boolean existePorId(int id) {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM jugador WHERE id_jugador = ?",
                Integer.class,
                id
        );

        return total != null && total > 0;
    }

    // Evita repetir el nombre dentro de una misma selección.
    public boolean existeNombreEnSeleccion(
            String nombre,
            int idSeleccion,
            int excluirId
    ) {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM jugador " +
                        "WHERE LOWER(nombre) = LOWER(?) " +
                        "AND id_seleccion = ? AND id_jugador <> ?",
                Integer.class,
                nombre,
                idSeleccion,
                excluirId
        );

        return total != null && total > 0;
    }

    // El dorsal debe ser único dentro de la misma selección.
    public boolean existeDorsalEnSeleccion(
            int dorsal,
            int idSeleccion,
            int excluirId
    ) {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM jugador " +
                        "WHERE dorsal = ? " +
                        "AND id_seleccion = ? AND id_jugador <> ?",
                Integer.class,
                dorsal,
                idSeleccion,
                excluirId
        );

        return total != null && total > 0;
    }
}