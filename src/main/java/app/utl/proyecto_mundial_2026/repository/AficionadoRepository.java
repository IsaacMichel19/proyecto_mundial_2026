package app.utl.proyecto_mundial_2026.repository;

import app.utl.proyecto_mundial_2026.entity.AficionadoEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AficionadoRepository {

    private final JdbcTemplate jdbcTemplate;

    public AficionadoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<AficionadoEntity> ROW_MAPPER = new RowMapper<AficionadoEntity>() {
        @Override
        public AficionadoEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
            AficionadoEntity entity = new AficionadoEntity();
            entity.setIdAficionado(rs.getInt("id_aficionado"));
            entity.setNombre(rs.getString("nombre"));
            entity.setPasaporte(rs.getString("pasaporte"));
            entity.setNacionalidad(rs.getString("nacionalidad"));
            return entity;
        }
    };

    public int crear(AficionadoEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_crear_aficionado(?, ?, ?)",
                entity.getNombre(),
                entity.getPasaporte(),
                entity.getNacionalidad()
        );
    }

    public List<AficionadoEntity> listar() {
        return jdbcTemplate.query("CALL sp_listar_aficionados()", ROW_MAPPER);
    }

    public int actualizar(AficionadoEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_actualizar_aficionado(?, ?, ?, ?)",
                entity.getIdAficionado(),
                entity.getNombre(),
                entity.getPasaporte(),
                entity.getNacionalidad()
        );
    }

    public int eliminar(Integer idAficionado) {
        return jdbcTemplate.update("CALL sp_eliminar_aficionado(?)", idAficionado);
    }

    // Consultas parametrizadas: verifican existencia y duplicados sin modificar datos.
    public boolean existePorId(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM aficionado WHERE id_aficionado = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeDuplicado1(String pasaporte, int excluirId) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM aficionado WHERE (UPPER(TRIM(pasaporte)) = UPPER(?)) AND id_aficionado <> ?", Integer.class, pasaporte, excluirId);
        return cantidad != null && cantidad > 0;
    }
}