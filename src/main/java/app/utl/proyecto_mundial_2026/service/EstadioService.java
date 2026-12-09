package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.EstadioDTO;
import app.utl.proyecto_mundial_2026.entity.EstadioEntity;
import app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException;
import app.utl.proyecto_mundial_2026.repository.EstadioRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EstadioService {

    private final EstadioRepository repository;

    public EstadioService(EstadioRepository repository) {
        this.repository = repository;
    }

    public EstadioDTO crear(EstadioDTO dto) {
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, 0);
        EstadioEntity entity = toEntity(dto);
        entity.setIdEstadio(null);
        repository.crear(entity);
        return toDTO(entity);
    }

    public List<EstadioDTO> listar() {
        List<EstadioEntity> entities = repository.listar();
        List<EstadioDTO> dtos = new ArrayList<>();
        for (EstadioEntity entity : entities) {
            dtos.add(toDTO(entity));
        }
        return dtos;
    }

    public EstadioDTO actualizar(Integer idEstadio, EstadioDTO dto) {
        validarId(idEstadio);
        comprobarExistencia(idEstadio);
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, idEstadio);
        EstadioEntity entity = toEntity(dto);
        entity.setIdEstadio(idEstadio);
        int rows = repository.actualizar(entity);
        if (rows == 0) {
            throw new ResourceNotFoundException("No se encontró el estadio con id: " + idEstadio);
        }
        return toDTO(entity);
    }

    public void eliminar(Integer idEstadio) {
        validarId(idEstadio);
        comprobarExistencia(idEstadio);
        int rows = repository.eliminar(idEstadio);
        if (rows == 0) {
            throw new ResourceNotFoundException("No se encontró el estadio con id: " + idEstadio);
        }
    }

    private void validarId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El idEstadio debe ser un número entero positivo.");
        }
    }

    private void validarDatos(EstadioDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Los datos del estadio no pueden ser nulos.");
        }
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del estadio es obligatorio.");
        }
        if (dto.getNombre().trim().length() > 120) {
            throw new IllegalArgumentException("El nombre del estadio no puede exceder 120 caracteres.");
        }
        if (dto.getCapacidad() == null || dto.getCapacidad() <= 0) {
            throw new IllegalArgumentException("La capacidad del estadio debe ser mayor que cero.");
        }
        if (dto.getIdCiudad() == null || dto.getIdCiudad() <= 0) {
            throw new IllegalArgumentException("El idCiudad debe ser un número entero positivo.");
        }
    }

    public EstadioEntity toEntity(EstadioDTO dto) {
        EstadioEntity entity = new EstadioEntity();
        entity.setIdEstadio(dto.getIdEstadio());
        entity.setNombre(dto.getNombre() != null ? dto.getNombre().trim() : null);
        entity.setCapacidad(dto.getCapacidad());
        entity.setIdCiudad(dto.getIdCiudad());
        return entity;
    }

    public EstadioDTO toDTO(EstadioEntity entity) {
        EstadioDTO dto = new EstadioDTO();
        dto.setIdEstadio(entity.getIdEstadio());
        dto.setNombre(entity.getNombre());
        dto.setCapacidad(entity.getCapacidad());
        dto.setIdCiudad(entity.getIdCiudad());
        return dto;
    }

    // Verificar el registro antes de actualizar o eliminar permite responder con HTTP 404.
    private void comprobarExistencia(Integer id) {
        if (!repository.existePorId(id)) {
            throw new app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException("No existe el registro con ID: " + id);
        }
    }

    // Validar relaciones y excluir el propio ID al actualizar evita falsos duplicados.
    private void validarRelacionesYDuplicados(EstadioDTO dto, int excluirId) {
        if (!dto.getNombre().matches(".\\p{L}.")) {
            throw new IllegalArgumentException("El nombre debe contener al menos una letra.");
        }
        if (!repository.existeCiudad(dto.getIdCiudad())) {
            throw new IllegalArgumentException("No existe el registro relacionado: Ciudad.");
        }
        if (repository.existeDuplicado1(dto.getNombre().trim(), dto.getIdCiudad(), excluirId)) {
            throw new IllegalArgumentException("Ya existe ese estadio en esa ciudad.");
        }
    }
}