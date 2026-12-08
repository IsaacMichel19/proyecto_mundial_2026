package app.utl.proyecto_mundial_2026.repository;

import app.utl.proyecto_mundial_2026.entity.GrupoFaseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GrupoFaseRepository {

    private final JdbcTemplate jdbcTemplate;

    public GrupoFaseRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<GrupoFaseEntity> rowMapper = (rs, rowNum) -> {
        GrupoFaseEntity entity = new GrupoFaseEntity();
        entity.setIdFase(rs.getInt("id_fase"));
        entity.setNombreFase(rs.getString("nombre_fase"));
        return entity;
    };

    public int crear(GrupoFaseEntity entity) {
        return jdbcTemplate.update("CALL sp_crear_fase(?)", entity.getNombreFase());
    }

    public List<GrupoFaseEntity> listar() {
        return jdbcTemplate.query("CALL sp_listar_fases()", rowMapper);
    }

    public int actualizar(GrupoFaseEntity entity) {
        return jdbcTemplate.update("CALL sp_actualizar_fase(?, ?)",
                entity.getIdFase(),
                entity.getNombreFase());
    }

    public int eliminar(int idFase) {
        return jdbcTemplate.update("CALL sp_eliminar_fase(?)", idFase);
    }

    // Consultas parametrizadas: verifican existencia y duplicados sin modificar datos.
    public boolean existePorId(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM grupo_fase WHERE id_fase = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeDuplicado1(String nombre, int excluirId) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM grupo_fase WHERE (LOWER(TRIM(nombre_fase)) = LOWER(?)) AND id_fase <> ?", Integer.class, nombre, excluirId);
        return cantidad != null && cantidad > 0;
    }
}