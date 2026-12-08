package app.utl.proyecto_mundial_2026.repository;

import app.utl.proyecto_mundial_2026.entity.ArbitroEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ArbitroRepository {

    private final JdbcTemplate jdbcTemplate;

    public ArbitroRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<ArbitroEntity> rowMapper = (rs, rowNum) -> {
        ArbitroEntity entity = new ArbitroEntity();

        entity.setIdArbitro(rs.getInt("id_arbitro"));
        entity.setNombre(rs.getString("nombre"));
        entity.setNacionalidad(rs.getString("nacionalidad"));
        entity.setCategoria(rs.getString("categoria"));

        return entity;
    };

    // CREAR
    public int crear(ArbitroEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_crear_arbitro(?, ?, ?)",
                entity.getNombre(),
                entity.getNacionalidad(),
                entity.getCategoria()
        );
    }

    // LISTAR
    public List<ArbitroEntity> listar() {
        return jdbcTemplate.query(
                "CALL sp_listar_arbitros()",
                rowMapper
        );
    }

    // COMPROBAR NOMBRE DUPLICADO
    public boolean existeNombre(String nombre, int idExcluir) {

        String sql = """
                SELECT COUNT(*)
                FROM arbitro
                WHERE LOWER(TRIM(nombre)) = LOWER(TRIM(?))
                AND id_arbitro <> ?
                """;

        Integer cantidad = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                nombre,
                idExcluir
        );

        return cantidad != null && cantidad > 0;
    }

    // COMPROBAR SI EXISTE EL ID
    public boolean existePorId(int id) {

        String sql = """
                SELECT COUNT(*)
                FROM arbitro
                WHERE id_arbitro = ?
                """;

        Integer cantidad = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                id
        );

        return cantidad != null && cantidad > 0;
    }

    // ACTUALIZAR
    public int actualizar(ArbitroEntity entity) {
        return jdbcTemplate.update(
                "CALL sp_actualizar_arbitro(?, ?, ?, ?)",
                entity.getIdArbitro(),
                entity.getNombre(),
                entity.getNacionalidad(),
                entity.getCategoria()
        );
    }

    // ELIMINAR
    public int eliminar(int idArbitro) {
        return jdbcTemplate.update(
                "CALL sp_eliminar_arbitro(?)",
                idArbitro
        );
    }
}