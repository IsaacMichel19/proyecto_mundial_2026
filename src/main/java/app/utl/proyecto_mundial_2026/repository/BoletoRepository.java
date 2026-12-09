package app.utl.proyecto_mundial_2026.repository;

import app.utl.proyecto_mundial_2026.entity.BoletoEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class BoletoRepository {

    private final JdbcTemplate jdbcTemplate;

    public BoletoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<BoletoEntity> ROW_MAPPER = new RowMapper<BoletoEntity>() {
        @Override
        public BoletoEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
            BoletoEntity entity = new BoletoEntity();
            entity.setIdBoleto(rs.getInt("id_boleto"));
            entity.setAsiento(rs.getString("asiento"));
            entity.setZona(rs.getString("zona"));
            entity.setPrecio(rs.getBigDecimal("precio"));
            entity.setIdPartido(rs.getInt("id_partido"));
            entity.setIdAficionado(rs.getInt("id_aficionado"));
            return entity;
        }
    };

    public int crear(BoletoEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_crear_boleto(?, ?, ?, ?, ?)",
                entity.getAsiento(),
                entity.getZona(),
                entity.getPrecio(),
                entity.getIdPartido(),
                entity.getIdAficionado()
        );
    }

    public List<BoletoEntity> listar() {
        return jdbcTemplate.query("CALL sp_listar_boletos()", ROW_MAPPER);
    }

    public int actualizar(BoletoEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_actualizar_boleto(?, ?, ?, ?, ?, ?)",
                entity.getIdBoleto(),
                entity.getAsiento(),
                entity.getZona(),
                entity.getPrecio(),
                entity.getIdPartido(),
                entity.getIdAficionado()
        );
    }

    public int eliminar(Integer idBoleto) {
        return jdbcTemplate.update("CALL sp_eliminar_boleto(?)", idBoleto);
    }

    // Consultas parametrizadas: verifican existencia y duplicados sin modificar datos.
    public boolean existePorId(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM boleto WHERE id_boleto = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeDuplicado1(Integer partido, String zona, String asiento, int excluirId) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM boleto WHERE (id_partido = ? AND LOWER(TRIM(zona)) = LOWER(?) AND LOWER(TRIM(asiento)) = LOWER(?)) AND id_boleto <> ?", Integer.class, partido, zona, asiento, excluirId);
        return cantidad != null && cantidad > 0;
    }

    public boolean existePartido(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM partido WHERE id_partido = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeAficionado(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM aficionado WHERE id_aficionado = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }
}