package app.utl.proyecto_mundial_2026.repository;

import app.utl.proyecto_mundial_2026.entity.PartidoEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public class PartidoRepository {

    private final JdbcTemplate jdbcTemplate;

    public PartidoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<PartidoEntity> rowMapper = (rs, rowNum) -> {
        PartidoEntity entity = new PartidoEntity();
        entity.setIdPartido(rs.getInt("id_partido"));
        entity.setIdFase(rs.getInt("id_fase"));
        entity.setIdEstadio(rs.getInt("id_estadio"));
        entity.setIdSeleccionLocal(rs.getInt("id_seleccion_local"));
        entity.setIdSeleccionVisitante(rs.getInt("id_seleccion_visitante"));
        entity.setIdSeleccionGanadora(rs.getObject("id_seleccion_ganadora", Integer.class));
        Timestamp ts = rs.getTimestamp("fecha_hora");
        if (ts != null) {
            entity.setFechaHora(ts.toLocalDateTime());
        }
        entity.setResultado(rs.getString("resultado"));
        return entity;
    };

    public int crear(PartidoEntity entity) {
        return jdbcTemplate.update("CALL sp_crear_partido(?, ?, ?, ?, ?, ?, ?)",
                entity.getIdFase(),
                entity.getIdEstadio(),
                entity.getIdSeleccionLocal(),
                entity.getIdSeleccionVisitante(),
                entity.getIdSeleccionGanadora(),
                entity.getFechaHora() != null ? Timestamp.valueOf(entity.getFechaHora()) : null,
                entity.getResultado());
    }

    public List<PartidoEntity> listar() {
        return jdbcTemplate.query("CALL sp_listar_partidos()", rowMapper);
    }

    public int actualizar(PartidoEntity entity) {
        return jdbcTemplate.update("CALL sp_actualizar_partido(?, ?, ?, ?, ?, ?, ?, ?)",
                entity.getIdPartido(),
                entity.getIdFase(),
                entity.getIdEstadio(),
                entity.getIdSeleccionLocal(),
                entity.getIdSeleccionVisitante(),
                entity.getIdSeleccionGanadora(),
                entity.getFechaHora() != null ? Timestamp.valueOf(entity.getFechaHora()) : null,
                entity.getResultado());
    }

    public int eliminar(int idPartido) {
        return jdbcTemplate.update("CALL sp_eliminar_partido(?)", idPartido);
    }

    // Consultas parametrizadas: verifican existencia y duplicados sin modificar datos.
    public boolean existePorId(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM partido WHERE id_partido = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeDuplicado1(Integer fase, Integer local, Integer visitante, int excluirId) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM partido WHERE (id_fase = ? AND ((id_seleccion_local = ? AND id_seleccion_visitante = ?) OR (id_seleccion_local = ? AND id_seleccion_visitante = ?))) AND id_partido <> ?", Integer.class, fase, local, visitante, visitante, local, excluirId);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeDuplicado2(java.time.LocalDateTime fecha, Integer estadio, Integer local, Integer visitante, int excluirId) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM partido WHERE (fecha_hora = ? AND (id_estadio = ? OR id_seleccion_local IN (?, ?) OR id_seleccion_visitante IN (?, ?))) AND id_partido <> ?", Integer.class, java.sql.Timestamp.valueOf(fecha), estadio, local, visitante, local, visitante, excluirId);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeFase(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM grupo_fase WHERE id_fase = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeEstadio(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM estadio WHERE id_estadio = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }

    public boolean existeSeleccion(Integer id) {
        Integer cantidad = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM seleccion WHERE id_seleccion = ?", Integer.class, id);
        return cantidad != null && cantidad > 0;
    }
}