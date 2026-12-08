package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.GrupoFaseDTO;
import app.utl.proyecto_mundial_2026.entity.GrupoFaseEntity;
import app.utl.proyecto_mundial_2026.repository.GrupoFaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GrupoFaseService {

    private final GrupoFaseRepository repository;

    public GrupoFaseService(GrupoFaseRepository repository) {
        this.repository = repository;
    }

    public void crear(GrupoFaseDTO dto) {
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, 0);
        GrupoFaseEntity entity = toEntity(dto);
        repository.crear(entity);
    }

    public List<GrupoFaseDTO> listar() {
        return repository.listar()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public void actualizar(int id, GrupoFaseDTO dto) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID de la fase debe ser mayor a 0.");
        }
        comprobarExistencia(id);
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, id);
        GrupoFaseEntity entity = toEntity(dto);
        entity.setIdFase(id);
        int filas = repository.actualizar(entity);
        if (filas == 0) {
            throw new IllegalArgumentException("No se encontró el grupo/fase con ID: " + id);
        }
    }

    public void eliminar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID de la fase debe ser mayor a 0.");
        }
        comprobarExistencia(id);
        int filas = repository.eliminar(id);
        if (filas == 0) {
            throw new IllegalArgumentException("No se encontró el grupo/fase con ID: " + id);
        }
    }

    private void validarDatos(GrupoFaseDTO dto) {
        if (dto == null || dto.getNombreFase() == null || dto.getNombreFase().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la fase es obligatorio.");
        }
        if (dto.getNombreFase().trim().length() > 60) {
            throw new IllegalArgumentException("El nombre de la fase no puede exceder 60 caracteres.");
        }
    }

    private GrupoFaseEntity toEntity(GrupoFaseDTO dto) {
        return new GrupoFaseEntity(dto.getIdFase(), dto.getNombreFase().trim());
    }

    private GrupoFaseDTO toDTO(GrupoFaseEntity entity) {
        return new GrupoFaseDTO(entity.getIdFase(), entity.getNombreFase());
    }

    // Verificar el registro antes de actualizar o eliminar permite responder con HTTP 404.
    private void comprobarExistencia(Integer id) {
        if (!repository.existePorId(id)) {
            throw new app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException("No existe el registro con ID: " + id);
        }
    }

    // Validar relaciones y excluir el propio ID al actualizar evita falsos duplicados.
    private void validarRelacionesYDuplicados(GrupoFaseDTO dto, int excluirId) {
        if (!dto.getNombreFase().matches(".\\p{L}.")) {
            throw new IllegalArgumentException("El nombre debe contener al menos una letra.");
        }
        if (repository.existeDuplicado1(dto.getNombreFase().trim(), excluirId)) {
            throw new IllegalArgumentException("Ya existe esa fase.");
        }
    }
}