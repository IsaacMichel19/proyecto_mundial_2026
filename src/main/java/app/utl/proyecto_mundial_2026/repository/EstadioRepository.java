package app.utl.proyecto_mundial_2026.repository;

import app.utl.proyecto_mundial_2026.entity.EstadioEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class EstadioRepository {

    private final JdbcTemplate jdbcTemplate;

    public EstadioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<EstadioEntity> ROW_MAPPER = new RowMapper<EstadioEntity>() {
        @Override
        public EstadioEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
            EstadioEntity entity = new EstadioEntity();
            entity.setIdEstadio(rs.getInt("id_estadio"));
            entity.setNombre(rs.getString("nombre"));
            entity.setCapacidad(rs.getInt("capacidad"));
            entity.setIdCiudad(rs.getInt("id_ciudad"));
            return entity;
        }
    };

    public int crear(EstadioEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_crear_estadio(?, ?, ?)",
                entity.getNombre(),
                entity.getCapacidad(),
                entity.getIdCiudad()
        );
    }

    public List<EstadioEntity> listar() {
        return jdbcTemplate.query("CALL sp_listar_estadios()", ROW_MAPPER);
    }

    public int actualizar(EstadioEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_actualizar_estadio(?, ?, ?, ?)",
                entity.getIdEstadio(),
                entity.getNombre(),
                entity.getCapacidad(),
                entity.getIdCiudad()
        );
    }

    public int eliminar(Integer idEstadio) {
        return jdbcTemplate.update("CALL sp_eliminar_estadio(?)", idEstadio);
    }

    // Consultas parametrizadas: verifican existencia y duplicados sin modificar datos.
    public boolean existePorId(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM estadio WHERE id_estadio = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeDuplicado1(String nombre, Integer ciudad, int excluirId) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM estadio WHERE (LOWER(TRIM(nombre)) = LOWER(?) AND id_ciudad = ?) AND id_estadio <> ?", Integer.class, nombre, ciudad, excluirId);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeCiudad(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM ciudad_sede WHERE id_ciudad = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }
}