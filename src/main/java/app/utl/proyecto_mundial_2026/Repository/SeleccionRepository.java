package app.utl.proyecto_mundial_2026.Repository;

import app.utl.proyecto_mundial_2026.Entities.SeleccionEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class SeleccionRepository {

    private final JdbcTemplate jdbcTemplate;

    public SeleccionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void crear(SeleccionEntity entity) {
        jdbcTemplate.update(
                "CALL sp_crear_seleccion(?, ?, ?, ?)",
                entity.getNombre(),
                entity.getConfederacion(),
                entity.getRankingFifa(),
                entity.getEstadoTorneo()
        );
    }

    public List<Map<String, Object>> listar() {
        return jdbcTemplate.queryForList(
                "CALL sp_listar_selecciones()"
        );
    }

    public void actualizar(SeleccionEntity entity) {
        jdbcTemplate.update(
                "CALL sp_actualizar_seleccion(?, ?, ?, ?, ?)",
                entity.getIdSeleccion(),
                entity.getNombre(),
                entity.getConfederacion(),
                entity.getRankingFifa(),
                entity.getEstadoTorneo()
        );
    }

    public void eliminar(int idSeleccion) {
        jdbcTemplate.update(
                "CALL sp_eliminar_seleccion(?)",
                idSeleccion
        );
    }

    // Comprueba si existe una selección con ese ID.
    public boolean existePorId(int id) {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM seleccion WHERE id_seleccion = ?",
                Integer.class,
                id
        );

        return total != null && total > 0;
    }

    // Comprueba si el nombre ya pertenece a otra selección.
    // Al actualizar, excluye el ID de la selección actual.
    public boolean existeNombre(String nombre, int excluirId) {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM seleccion " +
                        "WHERE LOWER(nombre) = LOWER(?) AND id_seleccion <> ?",
                Integer.class,
                nombre,
                excluirId
        );

        return total != null && total > 0;
    }
}