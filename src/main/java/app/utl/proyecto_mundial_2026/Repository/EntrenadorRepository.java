package app.utl.proyecto_mundial_2026.Repository;

import app.utl.proyecto_mundial_2026.Entities.EntrenadorEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class EntrenadorRepository {

    private final JdbcTemplate jdbcTemplate;

    public EntrenadorRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void crear(EntrenadorEntity entity) {
        jdbcTemplate.update(
                "CALL sp_crear_entrenador(?, ?, ?)",
                entity.getNombre(),
                entity.getRol(),
                entity.getIdSeleccion()
        );
    }

    public List<Map<String, Object>> listar() {
        return jdbcTemplate.queryForList(
                "CALL sp_listar_entrenadores()"
        );
    }

    public void actualizar(EntrenadorEntity entity) {
        jdbcTemplate.update(
                "CALL sp_actualizar_entrenador(?, ?, ?, ?)",
                entity.getIdEntrenador(),
                entity.getNombre(),
                entity.getRol(),
                entity.getIdSeleccion()
        );
    }

    public void eliminar(int idEntrenador) {
        jdbcTemplate.update(
                "CALL sp_eliminar_entrenador(?)",
                idEntrenador
        );
    }

    // Comprueba si existe un entrenador.
    public boolean existePorId(int id) {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM entrenador WHERE id_entrenador = ?",
                Integer.class,
                id
        );

        return total != null && total > 0;
    }

    // Evita repetir el mismo entrenador en una selección.
    public boolean existeNombreEnSeleccion(
            String nombre,
            int idSeleccion,
            int excluirId
    ) {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM entrenador " +
                        "WHERE LOWER(nombre) = LOWER(?) " +
                        "AND id_seleccion = ? AND id_entrenador <> ?",
                Integer.class,
                nombre,
                idSeleccion,
                excluirId
        );

        return total != null && total > 0;
    }
}