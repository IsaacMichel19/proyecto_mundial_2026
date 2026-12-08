package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.PartidoArbitroDTO;
import app.utl.proyecto_mundial_2026.entity.PartidoArbitroEntity;
import app.utl.proyecto_mundial_2026.repository.PartidoArbitroRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.dao.DataIntegrityViolationException;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PartidoArbitroService {

    private final PartidoArbitroRepository repository;

    private static final Set<String> ROLES_VALIDOS = Set.of(
            "Principal",
            "Asistente 1",
            "Asistente 2",
            "Cuarto árbitro"
    );

    private static final Map<String, String> NACIONALIDADES = Map.ofEntries(
            Map.entry("alemana", "Alemania"),
            Map.entry("argelina", "Argelia"),
            Map.entry("argentina", "Argentina"),
            Map.entry("australiana", "Australia"),
            Map.entry("brasilena", "Brasil"),
            Map.entry("canadiense", "Canadá"),
            Map.entry("chilena", "Chile"),
            Map.entry("colombiana", "Colombia"),
            Map.entry("costarricense", "Costa Rica"),
            Map.entry("eslovena", "Eslovenia"),
            Map.entry("espanola", "España"),
            Map.entry("estadounidense", "Estados Unidos"),
            Map.entry("francesa", "Francia"),
            Map.entry("gabonesa", "Gabón"),
            Map.entry("hondurena", "Honduras"),
            Map.entry("inglesa", "Inglaterra"),
            Map.entry("italiana", "Italia"),
            Map.entry("japonesa", "Japón"),
            Map.entry("libia", "Libia"),
            Map.entry("marroqui", "Marruecos"),
            Map.entry("mexicana", "México"),
            Map.entry("neerlandesa", "Países Bajos"),
            Map.entry("neozelandesa", "Nueva Zelanda"),
            Map.entry("noruega", "Noruega"),
            Map.entry("paraguaya", "Paraguay"),
            Map.entry("peruana", "Perú"),
            Map.entry("polaca", "Polonia"),
            Map.entry("portuguesa", "Portugal"),
            Map.entry("rumana", "Rumania"),
            Map.entry("salvadorena", "El Salvador"),
            Map.entry("sudafricana", "Sudáfrica"),
            Map.entry("sueca", "Suecia"),
            Map.entry("suiza", "Suiza"),
            Map.entry("uruguaya", "Uruguay"),
            Map.entry("venezolana", "Venezuela")
    );

    public PartidoArbitroService(
            PartidoArbitroRepository repository) {

        this.repository = repository;
    }

    @Transactional
    public void crear(PartidoArbitroDTO dto) {

        validarDatos(dto, 0);

        PartidoArbitroEntity entity = toEntity(dto);

        try {
            repository.crear(entity);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException(
                    "No se puede crear la asignación. " +
                            "Existe un registro duplicado o una restricción incumplida.",
                    e
            );
        }
    }

    public List<PartidoArbitroDTO> listar() {

        return repository.listar()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void actualizar(int id, PartidoArbitroDTO dto) {

        validarIdAsignacion(id);

        validarDatos(dto, id);

        PartidoArbitroEntity entity = toEntity(dto);
        entity.setIdPartidoArbitro(id);

        try {
            repository.actualizar(entity);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException(
                    "No se puede actualizar la asignación. " +
                            "Existe un registro duplicado o una restricción incumplida.",
                    e
            );
        }
    }

    @Transactional
    public void eliminar(int id) {

        validarIdAsignacion(id);

        repository.eliminar(id);
    }

    private void validarIdAsignacion(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID de la asignación debe ser mayor a 0."
            );
        }

        if (!repository.existeAsignacion(id)) {
            throw new app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException(
                    "No se encontró la asignación partido-árbitro con ID: " + id
            );
        }
    }

    private void validarDatos(
            PartidoArbitroDTO dto, int idExcluir) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Los datos de la asignación son obligatorios."
            );
        }

        if (dto.getIdPartido() == null
                || dto.getIdPartido() <= 0) {

            throw new IllegalArgumentException(
                    "El ID del partido debe ser mayor a 0."
            );
        }

        if (dto.getIdArbitro() == null
                || dto.getIdArbitro() <= 0) {

            throw new IllegalArgumentException(
                    "El ID del árbitro debe ser mayor a 0."
            );
        }

        if (dto.getRolDesempenado() == null
                || dto.getRolDesempenado().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El rol desempeñado es obligatorio."
            );
        }

        int idPartido = dto.getIdPartido();
        int idArbitro = dto.getIdArbitro();

        String rol = dto.getRolDesempenado().trim();

        if (!ROLES_VALIDOS.contains(rol)) {
            throw new IllegalArgumentException(
                    "Rol inválido. Los roles permitidos son: " +
                            "Principal, Asistente 1, Asistente 2 y Cuarto árbitro."
            );
        }

        if (!repository.existePartido(idPartido)) {
            throw new IllegalArgumentException(
                    "No existe un partido con ID: " + idPartido
            );
        }

        if (!repository.existeArbitro(idArbitro)) {
            throw new IllegalArgumentException(
                    "No existe un árbitro con ID: " + idArbitro
            );
        }

        // Excluir la asignación actual al editar y evitar duplicar árbitros o roles.
        if (repository.arbitroRepetido(
                idPartido, idArbitro, idExcluir)) {

            throw new IllegalArgumentException(
                    "Este árbitro ya está asignado a este partido."
            );
        }

        if (repository.rolOcupado(
                idPartido, rol, idExcluir)) {

            throw new IllegalArgumentException(
                    "El rol " + rol +
                            " ya está ocupado en este partido."
            );
        }

        if (repository.contarArbitros(
                idPartido, idExcluir) >= 4) {

            throw new IllegalArgumentException(
                    "El partido ya cuenta con cuatro árbitros."
            );
        }

        if (repository.arbitroEnMismaFase(
                idPartido, idArbitro, idExcluir)) {

            throw new IllegalArgumentException(
                    "Este árbitro ya está asignado a otro partido " +
                            "de la misma fase eliminatoria."
            );
        }

        if (repository.arbitroEnMismoHorario(
                idPartido, idArbitro, idExcluir)) {

            throw new IllegalArgumentException(
                    "Este árbitro ya tiene un partido asignado " +
                            "en la misma fecha y hora."
            );
        }

        validarCategoria(idArbitro, rol);

        validarNacionalidad(idPartido, idArbitro);
    }

    private void validarCategoria(int idArbitro, String rol) {

        String categoria = normalizar(
                repository.obtenerCategoria(idArbitro)
        );

        boolean categoriaValida = switch (rol) {

            case "Principal", "Cuarto árbitro" ->
                    categoria.equals("principal")
                            || categoria.equals("internacional");

            case "Asistente 1", "Asistente 2" ->
                    categoria.equals("asistente");

            default -> false;
        };

        if (!categoriaValida) {
            throw new IllegalArgumentException(
                    "La categoría del árbitro no es compatible " +
                            "con el rol solicitado."
            );
        }
    }

    private void validarNacionalidad(
            int idPartido, int idArbitro) {

        String nacionalidad = normalizar(
                repository.obtenerNacionalidad(idArbitro)
        );

        String pais = NACIONALIDADES.get(nacionalidad);

        if (pais == null) {
            throw new IllegalArgumentException(
                    "La nacionalidad del árbitro no está reconocida " +
                            "en el catálogo de nacionalidades."
            );
        }

        List<String> selecciones =
                repository.obtenerSeleccionesPartido(idPartido);

        for (String seleccion : selecciones) {

            if (normalizar(pais).equals(normalizar(seleccion))) {

                throw new IllegalArgumentException(
                        "El árbitro no puede participar porque tiene " +
                                "la misma nacionalidad que la selección de " +
                                seleccion + "."
                );
            }
        }
    }

    private String normalizar(String texto) {

        if (texto == null) {
            return "";
        }

        return Normalizer.normalize(
                        texto.trim(),
                        Normalizer.Form.NFD
                )
                .replaceAll("\\p{M}+", "")
                .toLowerCase(Locale.ROOT);
    }

    private PartidoArbitroEntity toEntity(
            PartidoArbitroDTO dto) {

        return new PartidoArbitroEntity(
                dto.getIdPartidoArbitro(),
                dto.getIdPartido(),
                dto.getIdArbitro(),
                dto.getRolDesempenado().trim()
        );
    }

    private PartidoArbitroDTO toDTO(
            PartidoArbitroEntity entity) {

        return new PartidoArbitroDTO(
                entity.getIdPartidoArbitro(),
                entity.getIdPartido(),
                entity.getIdArbitro(),
                entity.getRolDesempenado()
        );
    }
}