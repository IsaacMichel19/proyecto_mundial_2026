package app.utl.proyecto_mundial_2026.repository;

import app.utl.proyecto_mundial_2026.entity.PartidoArbitroEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PartidoArbitroRepository {

    private final JdbcTemplate jdbcTemplate;

    public PartidoArbitroRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<PartidoArbitroEntity> rowMapper = (rs, rowNum) -> {
        PartidoArbitroEntity entity = new PartidoArbitroEntity();
        entity.setIdPartidoArbitro(rs.getInt("id_partido_arbitro"));
        entity.setIdPartido(rs.getInt("id_partido"));
        entity.setIdArbitro(rs.getInt("id_arbitro"));
        entity.setRolDesempenado(rs.getString("rol_desempenado"));
        return entity;
    };

    private boolean existe(String sql, Object... parametros) {
        Integer total = jdbcTemplate.queryForObject(
                sql, Integer.class, parametros
        );

        return total != null && total > 0;
    }

    public int crear(PartidoArbitroEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_crear_partido_arbitro(?, ?, ?)",
                entity.getIdPartido(),
                entity.getIdArbitro(),
                entity.getRolDesempenado()
        );
    }

    public List<PartidoArbitroEntity> listar() {
        return jdbcTemplate.query(
                "CALL sp_listar_partido_arbitro()",
                rowMapper
        );
    }

    public int actualizar(PartidoArbitroEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_actualizar_partido_arbitro(?, ?, ?, ?)",
                entity.getIdPartidoArbitro(),
                entity.getIdPartido(),
                entity.getIdArbitro(),
                entity.getRolDesempenado()
        );
    }

    public int eliminar(int idPartidoArbitro) {
        return jdbcTemplate.update(
                "CALL sp_eliminar_partido_arbitro(?)",
                idPartidoArbitro
        );
    }

    public boolean existePartido(int idPartido) {
        return existe(
                "SELECT COUNT(*) FROM partido WHERE id_partido = ?",
                idPartido
        );
    }

    public boolean existeArbitro(int idArbitro) {
        return existe(
                "SELECT COUNT(*) FROM arbitro WHERE id_arbitro = ?",
                idArbitro
        );
    }

    public boolean existeAsignacion(int id) {
        return existe(
                """
                SELECT COUNT(*)
                FROM partido_arbitro
                WHERE id_partido_arbitro = ?
                """,
                id
        );
    }

    public boolean arbitroRepetido(
            int idPartido, int idArbitro, int idExcluir) {

        return existe(
                """
                SELECT COUNT(*)
                FROM partido_arbitro
                WHERE id_partido = ?
                AND id_arbitro = ?
                AND id_partido_arbitro <> ?
                """,
                idPartido, idArbitro, idExcluir
        );
    }

    public boolean rolOcupado(
            int idPartido, String rol, int idExcluir) {

        return existe(
                """
                SELECT COUNT(*)
                FROM partido_arbitro
                WHERE id_partido = ?
                AND rol_desempenado = ?
                AND id_partido_arbitro <> ?
                """,
                idPartido, rol, idExcluir
        );
    }

    public boolean arbitroEnMismaFase(
            int idPartido, int idArbitro, int idExcluir) {

        return existe(
                """
                SELECT COUNT(*)
                FROM partido_arbitro pa
                INNER JOIN partido p
                    ON pa.id_partido = p.id_partido
                WHERE pa.id_arbitro = ?
                AND p.id_fase = (
                    SELECT id_fase
                    FROM partido
                    WHERE id_partido = ?
                )
                AND pa.id_partido_arbitro <> ?
                """,
                idArbitro, idPartido, idExcluir
        );
    }

    public boolean arbitroEnMismoHorario(
            int idPartido, int idArbitro, int idExcluir) {

        return existe(
                """
                SELECT COUNT(*)
                FROM partido_arbitro pa
                INNER JOIN partido p
                    ON pa.id_partido = p.id_partido
                WHERE pa.id_arbitro = ?
                AND p.fecha_hora = (
                    SELECT fecha_hora
                    FROM partido
                    WHERE id_partido = ?
                )
                AND pa.id_partido_arbitro <> ?
                """,
                idArbitro, idPartido, idExcluir
        );
    }

    public int contarArbitros(
            int idPartido, int idExcluir) {

        Integer total = jdbcTemplate.queryForObject(
                """
                SELECT COUNT(*)
                FROM partido_arbitro
                WHERE id_partido = ?
                AND id_partido_arbitro <> ?
                """,
                Integer.class,
                idPartido, idExcluir
        );

        return total == null ? 0 : total;
    }

    public String obtenerCategoria(int idArbitro) {
        return jdbcTemplate.queryForObject(
                """
                SELECT categoria
                FROM arbitro
                WHERE id_arbitro = ?
                """,
                String.class,
                idArbitro
        );
    }

    public String obtenerNacionalidad(int idArbitro) {
        return jdbcTemplate.queryForObject(
                """
                SELECT nacionalidad
                FROM arbitro
                WHERE id_arbitro = ?
                """,
                String.class,
                idArbitro
        );
    }

    public List<String> obtenerSeleccionesPartido(int idPartido) {
        return jdbcTemplate.queryForList(
                """
                SELECT s.nombre
                FROM seleccion s
                INNER JOIN partido p
                    ON s.id_seleccion IN (
                        p.id_seleccion_local,
                        p.id_seleccion_visitante
                    )
                WHERE p.id_partido = ?
                """,
                String.class,
                idPartido
        );
    }
}