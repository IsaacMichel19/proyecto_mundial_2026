package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.AficionadoDTO;
import app.utl.proyecto_mundial_2026.entity.AficionadoEntity;
import app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException;
import app.utl.proyecto_mundial_2026.repository.AficionadoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AficionadoService {

    private final AficionadoRepository repository;

    public AficionadoService(AficionadoRepository repository) {
        this.repository = repository;
    }

    public AficionadoDTO crear(AficionadoDTO dto) {
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, 0);
        AficionadoEntity entity = toEntity(dto);
        entity.setIdAficionado(null);
        repository.crear(entity);
        return toDTO(entity);
    }

    public List<AficionadoDTO> listar() {
        List<AficionadoEntity> entities = repository.listar();
        List<AficionadoDTO> dtos = new ArrayList<>();
        for (AficionadoEntity entity : entities) {
            dtos.add(toDTO(entity));
        }
        return dtos;
    }

    public AficionadoDTO actualizar(Integer idAficionado, AficionadoDTO dto) {
        validarId(idAficionado);
        comprobarExistencia(idAficionado);
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, idAficionado);
        AficionadoEntity entity = toEntity(dto);
        entity.setIdAficionado(idAficionado);
        int rows = repository.actualizar(entity);
        if (rows == 0) {
            throw new ResourceNotFoundException("No se encontró el aficionado con id: " + idAficionado);
        }
        return toDTO(entity);
    }

    public void eliminar(Integer idAficionado) {
        validarId(idAficionado);
        comprobarExistencia(idAficionado);
        int rows = repository.eliminar(idAficionado);
        if (rows == 0) {
            throw new ResourceNotFoundException("No se encontró el aficionado con id: " + idAficionado);
        }
    }

    private void validarId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El idAficionado debe ser un número entero positivo.");
        }
    }

    private void validarDatos(AficionadoDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Los datos del aficionado no pueden ser nulos.");
        }
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del aficionado es obligatorio.");
        }
        if (dto.getNombre().trim().length() > 120) {
            throw new IllegalArgumentException("El nombre del aficionado no puede exceder 120 caracteres.");
        }
        if (dto.getPasaporte() == null || dto.getPasaporte().trim().isEmpty()) {
            throw new IllegalArgumentException("El pasaporte del aficionado es obligatorio.");
        }
        if (dto.getPasaporte().trim().length() > 40) {
            throw new IllegalArgumentException("El pasaporte no puede exceder 40 caracteres.");
        }
        if (dto.getNacionalidad() == null || dto.getNacionalidad().trim().isEmpty()) {
            throw new IllegalArgumentException("La nacionalidad del aficionado es obligatoria.");
        }
        if (dto.getNacionalidad().trim().length() > 80) {
            throw new IllegalArgumentException("La nacionalidad no puede exceder 80 caracteres.");
        }
    }

    public AficionadoEntity toEntity(AficionadoDTO dto) {
        AficionadoEntity entity = new AficionadoEntity();
        entity.setIdAficionado(dto.getIdAficionado());
        entity.setNombre(dto.getNombre() != null ? dto.getNombre().trim() : null);
        entity.setPasaporte(dto.getPasaporte() != null ? dto.getPasaporte().trim() : null);
        entity.setNacionalidad(dto.getNacionalidad() != null ? dto.getNacionalidad().trim() : null);
        return entity;
    }

    public AficionadoDTO toDTO(AficionadoEntity entity) {
        AficionadoDTO dto = new AficionadoDTO();
        dto.setIdAficionado(entity.getIdAficionado());
        dto.setNombre(entity.getNombre());
        dto.setPasaporte(entity.getPasaporte());
        dto.setNacionalidad(entity.getNacionalidad());
        return dto;
    }

    // Verificar el registro antes de actualizar o eliminar permite responder con HTTP 404.
    private void comprobarExistencia(Integer id) {
        if (!repository.existePorId(id)) {
            throw new app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException("No existe el registro con ID: " + id);
        }
    }

    // Validar relaciones y excluir el propio ID al actualizar evita falsos duplicados.
    private void validarRelacionesYDuplicados(AficionadoDTO dto, int excluirId) {
        if (!dto.getPasaporte().trim().matches("[A-Za-z0-9]+")) {
            throw new IllegalArgumentException("El pasaporte debe ser alfanumérico.");
        }
        if (!dto.getNacionalidad().trim().matches("[\\p{L}\\p{M}]+(?:[ '’.-][\\p{L}\\p{M}]+)*")) {
            throw new IllegalArgumentException("El campo nacionalidad debe contener letras y separadores válidos.");
        }
        if (!dto.getNombre().trim().matches("[\\p{L}\\p{M}]+(?:[ '’.-][\\p{L}\\p{M}]+)*")) {
            throw new IllegalArgumentException("El campo nombre debe contener letras y separadores válidos.");
        }
        if (repository.existeDuplicado1(dto.getPasaporte().trim(), excluirId)) {
            throw new IllegalArgumentException("Ya existe un aficionado con ese pasaporte.");
        }
    }
}