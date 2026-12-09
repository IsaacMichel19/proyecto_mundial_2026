package app.utl.proyecto_mundial_2026.repository;

import app.utl.proyecto_mundial_2026.entity.CiudadSedeEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CiudadSedeRepository {

    private final JdbcTemplate jdbcTemplate;

    public CiudadSedeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<CiudadSedeEntity> ROW_MAPPER = new RowMapper<CiudadSedeEntity>() {
        @Override
        public CiudadSedeEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
            CiudadSedeEntity entity = new CiudadSedeEntity();
            entity.setIdCiudad(rs.getInt("id_ciudad"));
            entity.setNombre(rs.getString("nombre"));
            entity.setPais(rs.getString("pais"));
            return entity;
        }
    };

    public int crear(CiudadSedeEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_crear_ciudad(?, ?)",
                entity.getNombre(),
                entity.getPais()
        );
    }

    public List<CiudadSedeEntity> listar() {
        return jdbcTemplate.query("CALL sp_listar_ciudades()", ROW_MAPPER);
    }

    public int actualizar(CiudadSedeEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_actualizar_ciudad(?, ?, ?)",
                entity.getIdCiudad(),
                entity.getNombre(),
                entity.getPais()
        );
    }

    public int eliminar(Integer idCiudad) {
        return jdbcTemplate.update("CALL sp_eliminar_ciudad(?)", idCiudad);
    }

    // Consultas parametrizadas: verifican existencia y duplicados sin modificar datos.
    public boolean existePorId(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM ciudad_sede WHERE id_ciudad = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeDuplicado1(String nombre, String pais, int excluirId) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM ciudad_sede WHERE (LOWER(TRIM(nombre)) = LOWER(?) AND LOWER(TRIM(pais)) = LOWER(?)) AND id_ciudad <> ?", Integer.class, nombre, pais, excluirId);
        return cantidad != null && cantidad > 0;
    }
}