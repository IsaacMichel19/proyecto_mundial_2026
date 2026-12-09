package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.BoletoDTO;
import app.utl.proyecto_mundial_2026.entity.BoletoEntity;
import app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException;
import app.utl.proyecto_mundial_2026.repository.BoletoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class BoletoService {

    private final BoletoRepository repository;

    public BoletoService(BoletoRepository repository) {
        this.repository = repository;
    }

    public BoletoDTO crear(BoletoDTO dto) {
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, 0);
        BoletoEntity entity = toEntity(dto);
        entity.setIdBoleto(null);
        repository.crear(entity);
        return toDTO(entity);
    }

    public List<BoletoDTO> listar() {
        List<BoletoEntity> entities = repository.listar();
        List<BoletoDTO> dtos = new ArrayList<>();
        for (BoletoEntity entity : entities) {
            dtos.add(toDTO(entity));
        }
        return dtos;
    }

    public BoletoDTO actualizar(Integer idBoleto, BoletoDTO dto) {
        validarId(idBoleto);
        comprobarExistencia(idBoleto);
        validarDatos(dto);
        validarRelacionesYDuplicados(dto, idBoleto);
        BoletoEntity entity = toEntity(dto);
        entity.setIdBoleto(idBoleto);
        int rows = repository.actualizar(entity);
        if (rows == 0) {
            throw new ResourceNotFoundException("No se encontró el boleto con id: " + idBoleto);
        }
        return toDTO(entity);
    }

    public void eliminar(Integer idBoleto) {
        validarId(idBoleto);
        comprobarExistencia(idBoleto);
        int rows = repository.eliminar(idBoleto);
        if (rows == 0) {
            throw new ResourceNotFoundException("No se encontró el boleto con id: " + idBoleto);
        }
    }

    private void validarId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El idBoleto debe ser un número entero positivo.");
        }
    }

    private void validarDatos(BoletoDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Los datos del boleto no pueden ser nulos.");
        }
        if (dto.getAsiento() == null || dto.getAsiento().trim().isEmpty()) {
            throw new IllegalArgumentException("El asiento del boleto es obligatorio.");
        }
        if (dto.getAsiento().trim().length() > 20) {
            throw new IllegalArgumentException("El asiento no puede exceder 20 caracteres.");
        }
        if (dto.getZona() == null || dto.getZona().trim().isEmpty()) {
            throw new IllegalArgumentException("La zona del boleto es obligatoria.");
        }
        if (dto.getZona().trim().length() > 60) {
            throw new IllegalArgumentException("La zona no puede exceder 60 caracteres.");
        }
        if (dto.getPrecio() == null || dto.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio del boleto debe ser mayor que cero.");
        }
        if (dto.getIdPartido() == null || dto.getIdPartido() <= 0) {
            throw new IllegalArgumentException("El idPartido debe ser un número entero positivo.");
        }
        if (dto.getIdAficionado() == null || dto.getIdAficionado() <= 0) {
            throw new IllegalArgumentException("El idAficionado debe ser un número entero positivo.");
        }
    }

    public BoletoEntity toEntity(BoletoDTO dto) {
        BoletoEntity entity = new BoletoEntity();
        entity.setIdBoleto(dto.getIdBoleto());
        entity.setAsiento(dto.getAsiento() != null ? dto.getAsiento().trim() : null);
        entity.setZona(dto.getZona() != null ? dto.getZona().trim() : null);
        entity.setPrecio(dto.getPrecio());
        entity.setIdPartido(dto.getIdPartido());
        entity.setIdAficionado(dto.getIdAficionado());
        return entity;
    }

    public BoletoDTO toDTO(BoletoEntity entity) {
        BoletoDTO dto = new BoletoDTO();
        dto.setIdBoleto(entity.getIdBoleto());
        dto.setAsiento(entity.getAsiento());
        dto.setZona(entity.getZona());
        dto.setPrecio(entity.getPrecio());
        dto.setIdPartido(entity.getIdPartido());
        dto.setIdAficionado(entity.getIdAficionado());
        return dto;
    }

    // Verificar el registro antes de actualizar o eliminar permite responder con HTTP 404.
    private void comprobarExistencia(Integer id) {
        if (!repository.existePorId(id)) {
            throw new app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException("No existe el registro con ID: " + id);
        }
    }

    // Validar relaciones y excluir el propio ID al actualizar evita falsos duplicados.
    private void validarRelacionesYDuplicados(BoletoDTO dto, int excluirId) {
        if (dto.getPrecio().compareTo(new BigDecimal("99999999.99")) > 0 || dto.getPrecio().stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("El precio debe ajustarse a DECIMAL(10,2).");
        }
        if (!repository.existeAficionado(dto.getIdAficionado())) {
            throw new IllegalArgumentException("No existe el registro relacionado: Aficionado.");
        }
        if (!repository.existePartido(dto.getIdPartido())) {
            throw new IllegalArgumentException("No existe el registro relacionado: Partido.");
        }
        if (repository.existeDuplicado1(dto.getIdPartido(), dto.getZona().trim(), dto.getAsiento().trim(), excluirId)) {
            throw new IllegalArgumentException("Ese asiento ya está ocupado en esa zona del partido.");
        }
    }
}