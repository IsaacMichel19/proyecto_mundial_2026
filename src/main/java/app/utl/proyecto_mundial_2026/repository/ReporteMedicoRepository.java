package app.utl.proyecto_mundial_2026.repository;

import app.utl.proyecto_mundial_2026.entity.ReporteMedicoEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class ReporteMedicoRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReporteMedicoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void crear(ReporteMedicoEntity entity) {
        jdbcTemplate.update(
                "CALL sp_crear_reporte_medico(?, ?, ?)",
                entity.getDiagnostico(),
                entity.getDiasBaja(),
                entity.getIdJugador()
        );
    }

    public List<Map<String, Object>> listar() {
        return jdbcTemplate.queryForList("CALL sp_listar_reportes_medicos()");
    }

    public void actualizar(ReporteMedicoEntity entity) {
        jdbcTemplate.update(
                "CALL sp_actualizar_reporte_medico(?, ?, ?, ?)",
                entity.getIdReporte(),
                entity.getDiagnostico(),
                entity.getDiasBaja(),
                entity.getIdJugador()
        );
    }

    public void eliminar(int idReporte) {
        jdbcTemplate.update("CALL sp_eliminar_reporte_medico(?)", idReporte);
    }

    public boolean existePorId(int id) {
        Integer total = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM reporte_medico WHERE id_reporte = ?", Integer.class, id);
        return total != null && total > 0;
    }

    public boolean existeReporte(String diagnostico, int jugador, int dias, Integer excluirId) {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM reporte_medico WHERE LOWER(TRIM(diagnostico)) = LOWER(TRIM(?)) AND id_jugador = ? AND dias_baja = ? AND (? IS NULL OR id_reporte <> ?)",
                Integer.class, diagnostico, jugador, dias, excluirId, excluirId);
        return total != null && total > 0;
    }
}
