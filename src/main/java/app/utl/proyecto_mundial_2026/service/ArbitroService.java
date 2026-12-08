package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.ArbitroDTO;
import app.utl.proyecto_mundial_2026.entity.ArbitroEntity;
import app.utl.proyecto_mundial_2026.repository.ArbitroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class ArbitroService {

    private final ArbitroRepository repository;

    public ArbitroService(ArbitroRepository repository) {
        this.repository = repository;
    }

    // Permite letras, acentos, espacios, apóstrofes y guiones.
    private static final Pattern TEXTO_VALIDO = Pattern.compile(
            "^[\\p{L}\\p{M}]+(?:[ '\\u2019-][\\p{L}\\p{M}]+)*$"
    );

    // CREAR ARBITRO
    public void crear(ArbitroDTO dto) {

        validarDatos(dto);

        String nombre = limpiar(dto.getNombre());

        if (repository.existeNombre(nombre, 0)) {
            throw new IllegalArgumentException(
                    "Ya existe un árbitro registrado con ese nombre."
            );
        }

        repository.crear(toEntity(dto));
    }

    // LISTAR ARBITROS
    public List<ArbitroDTO> listar() {

        return repository.listar()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // ACTUALIZAR ARBITRO
    public void actualizar(int id, ArbitroDTO dto) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del árbitro debe ser mayor a 0."
            );
        }

        validarDatos(dto);

        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No se encontró el árbitro con ID: " + id
            );
        }

        String nombre = limpiar(dto.getNombre());

        if (repository.existeNombre(nombre, id)) {
            throw new IllegalArgumentException(
                    "Ya existe otro árbitro con ese nombre."
            );
        }

        ArbitroEntity entity = toEntity(dto);
        entity.setIdArbitro(id);

        repository.actualizar(entity);
    }

    // ELIMINAR ARBITRO
    public void eliminar(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del árbitro debe ser mayor a 0."
            );
        }

        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No se encontró el árbitro con ID: " + id
            );
        }

        repository.eliminar(id);
    }

    // VALIDAR TODOS LOS DATOS
    private void validarDatos(ArbitroDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Los datos del árbitro son obligatorios."
            );
        }

        validarTexto(dto.getNombre(), "nombre", 120);

        validarTexto(dto.getNacionalidad(), "nacionalidad", 80);

        validarTexto(dto.getCategoria(), "categoría", 60);
        // Las categorías deben ser compatibles con los roles de PartidoArbitroService.
        if (!java.util.Set.of("principal", "internacional", "asistente")
                .contains(limpiar(dto.getCategoria()).toLowerCase(java.util.Locale.ROOT))) {
            throw new IllegalArgumentException("Categoría inválida: Principal, Internacional o Asistente.");
        }
    }

    // VALIDAR TEXTO
    private void validarTexto(String valor, String campo, int maximo) {

        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El campo " + campo + " es obligatorio."
            );
        }

        String texto = limpiar(valor);

        if (texto.length() > maximo) {
            throw new IllegalArgumentException(
                    "El campo " + campo + " no puede exceder "
                            + maximo + " caracteres."
            );
        }

        if (!TEXTO_VALIDO.matcher(texto).matches()) {
            throw new IllegalArgumentException(
                    "El campo " + campo
                            + " solo debe contener letras, espacios, "
                            + "acentos, apóstrofes o guiones."
            );
        }
    }

    // QUITAR ESPACIOS EXTRAS
    private String limpiar(String texto) {
        return texto.trim().replaceAll("\\s+", " ");
    }

    // CONVERTIR DTO A ENTITY
    private ArbitroEntity toEntity(ArbitroDTO dto) {

        return new ArbitroEntity(
                dto.getIdArbitro(),
                limpiar(dto.getNombre()),
                limpiar(dto.getNacionalidad()),
                limpiar(dto.getCategoria())
        );
    }

    // CONVERTIR ENTITY A DTO
    private ArbitroDTO toDTO(ArbitroEntity entity) {

        return new ArbitroDTO(
                entity.getIdArbitro(),
                entity.getNombre(),
                entity.getNacionalidad(),
                entity.getCategoria()
        );
    }
}