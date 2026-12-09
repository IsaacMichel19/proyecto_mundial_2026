package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.CiudadSedeDTO;
import app.utl.proyecto_mundial_2026.entity.CiudadSedeEntity;
import app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException;
import app.utl.proyecto_mundial_2026.repository.CiudadSedeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CiudadSedeService {

    private final CiudadSedeRepository repository;

    public CiudadSedeService(CiudadSedeRepository repository) {
        this.repository = repository;
    }

    public CiudadSedeDTO crear(CiudadSedeDTO dto) {
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, 0);
        CiudadSedeEntity entity = toEntity(dto);
        entity.setIdCiudad(null);
        repository.crear(entity);
        return toDTO(entity);
    }

    public List<CiudadSedeDTO> listar() {
        List<CiudadSedeEntity> entities = repository.listar();
        List<CiudadSedeDTO> dtos = new ArrayList<>();
        for (CiudadSedeEntity entity : entities) {
            dtos.add(toDTO(entity));
        }
        return dtos;
    }

    public CiudadSedeDTO actualizar(Integer idCiudad, CiudadSedeDTO dto) {
        validarId(idCiudad);
        comprobarExistencia(idCiudad);
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, idCiudad);
        CiudadSedeEntity entity = toEntity(dto);
        entity.setIdCiudad(idCiudad);
        int rows = repository.actualizar(entity);
        if (rows == 0) {
            throw new ResourceNotFoundException("No se encontró la ciudad sede con id: " + idCiudad);
        }
        return toDTO(entity);
    }

    public void eliminar(Integer idCiudad) {
        validarId(idCiudad);
        comprobarExistencia(idCiudad);
        int rows = repository.eliminar(idCiudad);
        if (rows == 0) {
            throw new ResourceNotFoundException("No se encontró la ciudad sede con id: " + idCiudad);
        }
    }

    private void validarId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El idCiudad debe ser un número entero positivo.");
        }
    }

    private void validarDatos(CiudadSedeDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Los datos de la ciudad sede no pueden ser nulos.");
        }
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la ciudad sede es obligatorio.");
        }
        if (dto.getNombre().trim().length() > 100) {
            throw new IllegalArgumentException("El nombre de la ciudad sede no puede exceder 100 caracteres.");
        }
        if (dto.getPais() == null || dto.getPais().trim().isEmpty()) {
            throw new IllegalArgumentException("El país de la ciudad sede es obligatorio.");
        }
        if (dto.getPais().trim().length() > 80) {
            throw new IllegalArgumentException("El país no puede exceder 80 caracteres.");
        }
    }

    public CiudadSedeEntity toEntity(CiudadSedeDTO dto) {
        CiudadSedeEntity entity = new CiudadSedeEntity();
        entity.setIdCiudad(dto.getIdCiudad());
        entity.setNombre(dto.getNombre() != null ? dto.getNombre().trim() : null);
        entity.setPais(dto.getPais() != null ? dto.getPais().trim() : null);
        return entity;
    }

    public CiudadSedeDTO toDTO(CiudadSedeEntity entity) {
        CiudadSedeDTO dto = new CiudadSedeDTO();
        dto.setIdCiudad(entity.getIdCiudad());
        dto.setNombre(entity.getNombre());
        dto.setPais(entity.getPais());
        return dto;
    }

    // Verificar el registro antes de actualizar o eliminar permite responder con HTTP 404.
    private void comprobarExistencia(Integer id) {
        if (!repository.existePorId(id)) {
            throw new app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException("No existe el registro con ID: " + id);
        }
    }

    // Validar relaciones y excluir el propio ID al actualizar evita falsos duplicados.
    private void validarRelacionesYDuplicados(CiudadSedeDTO dto, int excluirId) {
        if (!dto.getPais().trim().matches("[\\p{L}\\p{M}]+(?:[ '’.-][\\p{L}\\p{M}]+)*")) {
            throw new IllegalArgumentException("El campo país debe contener letras y separadores válidos.");
        }
        if (!dto.getNombre().trim().matches("[\\p{L}\\p{M}]+(?:[ '’.-][\\p{L}\\p{M}]+)*")) {
            throw new IllegalArgumentException("El campo nombre debe contener letras y separadores válidos.");
        }
        if (repository.existeDuplicado1(dto.getNombre().trim(), dto.getPais().trim(), excluirId)) {
            throw new IllegalArgumentException("Ya existe esa ciudad en ese país.");
        }
    }
}