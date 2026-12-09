package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.PartidoDTO;
import app.utl.proyecto_mundial_2026.entity.PartidoEntity;
import app.utl.proyecto_mundial_2026.repository.PartidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PartidoService {

    private final PartidoRepository repository;

    public PartidoService(PartidoRepository repository) {
        this.repository = repository;
    }

    public void crear(PartidoDTO dto) {
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, 0);
        repository.crear(toEntity(dto));
    }

    public List<PartidoDTO> listar() {
        return repository.listar()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public void actualizar(int id, PartidoDTO dto) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID del partido debe ser mayor a 0.");
        }
        comprobarExistencia(id);
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, id);
        PartidoEntity entity = toEntity(dto);
        entity.setIdPartido(id);
        int filas = repository.actualizar(entity);
        if (filas == 0) {
            throw new IllegalArgumentException("No se encontró el partido con ID: " + id);
        }
    }

    public void eliminar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID del partido debe ser mayor a 0.");
        }
        comprobarExistencia(id);
        int filas = repository.eliminar(id);
        if (filas == 0) {
            throw new IllegalArgumentException("No se encontró el partido con ID: " + id);
        }
    }

    private void validarDatos(PartidoDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Los datos del partido son obligatorios.");
        }
        if (dto.getIdFase() == null || dto.getIdFase() <= 0) {
            throw new IllegalArgumentException("El ID de fase es obligatorio y debe ser mayor a 0.");
        }
        if (dto.getIdEstadio() == null || dto.getIdEstadio() <= 0) {
            throw new IllegalArgumentException("El ID de estadio es obligatorio y debe ser mayor a 0.");
        }
        if (dto.getIdSeleccionLocal() == null || dto.getIdSeleccionLocal() <= 0) {
            throw new IllegalArgumentException("El ID de selección local es obligatorio y debe ser mayor a 0.");
        }
        if (dto.getIdSeleccionVisitante() == null || dto.getIdSeleccionVisitante() <= 0) {
            throw new IllegalArgumentException("El ID de selección visitante es obligatorio y debe ser mayor a 0.");
        }
        if (dto.getIdSeleccionLocal().equals(dto.getIdSeleccionVisitante())) {
            throw new IllegalArgumentException("La selección local y la visitante no pueden ser la misma.");
        }
        if (dto.getIdSeleccionGanadora() != null
                && !dto.getIdSeleccionGanadora().equals(dto.getIdSeleccionLocal())
                && !dto.getIdSeleccionGanadora().equals(dto.getIdSeleccionVisitante())) {
            throw new IllegalArgumentException("La selección ganadora debe ser la local, la visitante o null.");
        }
        if (dto.getFechaHora() == null) {
            throw new IllegalArgumentException("La fecha y hora del partido son obligatorias.");
        }
        if (dto.getResultado() == null || dto.getResultado().trim().isEmpty()) {
            throw new IllegalArgumentException("El resultado del partido es obligatorio.");
        }
        if (dto.getResultado().trim().length() > 50) {
            throw new IllegalArgumentException("El resultado no puede exceder 50 caracteres.");
        }
    }

    private PartidoEntity toEntity(PartidoDTO dto) {
        return new PartidoEntity(
                dto.getIdPartido(),
                dto.getIdFase(),
                dto.getIdEstadio(),
                dto.getIdSeleccionLocal(),
                dto.getIdSeleccionVisitante(),
                dto.getIdSeleccionGanadora(),
                dto.getFechaHora(),
                dto.getResultado().trim()
        );
    }

    private PartidoDTO toDTO(PartidoEntity entity) {
        return new PartidoDTO(
                entity.getIdPartido(),
                entity.getIdFase(),
                entity.getIdEstadio(),
                entity.getIdSeleccionLocal(),
                entity.getIdSeleccionVisitante(),
                entity.getIdSeleccionGanadora(),
                entity.getFechaHora(),
                entity.getResultado()
        );
    }

    // Verificar el registro antes de actualizar o eliminar permite responder con HTTP 404.
    private void comprobarExistencia(Integer id) {
        if (!repository.existePorId(id)) {
            throw new app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException("No existe el registro con ID: " + id);
        }
    }

    // Validar relaciones y excluir el propio ID al actualizar evita falsos duplicados.
    private void validarRelacionesYDuplicados(PartidoDTO dto, int excluirId) {
        if (!repository.existeSeleccion(dto.getIdSeleccionVisitante())) {
            throw new IllegalArgumentException("No existe el registro relacionado: Seleccion.");
        }
        if (!repository.existeSeleccion(dto.getIdSeleccionLocal())) {
            throw new IllegalArgumentException("No existe el registro relacionado: Seleccion.");
        }
        if (!repository.existeEstadio(dto.getIdEstadio())) {
            throw new IllegalArgumentException("No existe el registro relacionado: Estadio.");
        }
        if (!repository.existeFase(dto.getIdFase())) {
            throw new IllegalArgumentException("No existe el registro relacionado: Fase.");
        }
        if (repository.existeDuplicado1(dto.getIdFase(), dto.getIdSeleccionLocal(), dto.getIdSeleccionVisitante(), excluirId)) {
            throw new IllegalArgumentException("Ya existe un partido entre esas selecciones en esa fase.");
        }
        if (repository.existeDuplicado2(dto.getFechaHora(), dto.getIdEstadio(), dto.getIdSeleccionLocal(), dto.getIdSeleccionVisitante(), excluirId)) {
            throw new IllegalArgumentException("El estadio o una selección ya tiene un partido a esa hora.");
        }
    }
}