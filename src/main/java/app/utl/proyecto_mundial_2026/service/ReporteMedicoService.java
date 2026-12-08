
package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.ReporteMedicoDTO;
import app.utl.proyecto_mundial_2026.entity.ReporteMedicoEntity;
import app.utl.proyecto_mundial_2026.repository.ReporteMedicoRepository;
import app.utl.proyecto_mundial_2026.repository.JugadorRepository;
import org.springframework.stereotype.Service;
import app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Map;

@Service
public class ReporteMedicoService {

    private final ReporteMedicoRepository repository;
    private final JugadorRepository jugadorRepository;

    // Inyección de dependencias mediante constructor.
    public ReporteMedicoService(ReporteMedicoRepository repository, JugadorRepository jugadorRepository) {
        this.repository = repository;
        this.jugadorRepository = jugadorRepository;
    }

    // Registrar un reporte médico después de validar sus datos.
    public void crear(ReporteMedicoDTO dto) {
        validarDTO(dto);
        validarRelacionesYDuplicados(dto, null);

        ReporteMedicoEntity entity = new ReporteMedicoEntity(
                null,
                dto.getDiagnostico().trim(),
                dto.getDiasBaja(),
                dto.getIdJugador()
        );

        repository.crear(entity);
    }

    // Consultar todos los reportes médicos.
    public List<Map<String, Object>> listar() {
        return repository.listar();
    }

    // Actualizar un reporte médico existente.
    public void actualizar(int id, ReporteMedicoDTO dto) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del reporte médico debe ser mayor a 0"
            );
        }

        verificarExistencia(id);
        validarDTO(dto);
        validarRelacionesYDuplicados(dto, id);

        ReporteMedicoEntity entity = new ReporteMedicoEntity(
                id,
                dto.getDiagnostico().trim(),
                dto.getDiasBaja(),
                dto.getIdJugador()
        );

        repository.actualizar(entity);
    }

    // Eliminar un reporte médico por su ID.
    public void eliminar(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del reporte médico debe ser mayor a 0"
            );
        }

        verificarExistencia(id);
        repository.eliminar(id);
    }

    // Validar los datos del reporte médico.
    private void validarDTO(ReporteMedicoDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Los datos del reporte médico son obligatorios"
            );
        }

        // Validar diagnóstico.
        if (dto.getDiagnostico() == null ||
                dto.getDiagnostico().isBlank()) {

            throw new IllegalArgumentException(
                    "El diagnóstico es obligatorio"
            );
        }

        // Validar que los días de baja no sean negativos.
        if (dto.getDiasBaja() == null || dto.getDiasBaja() < 0) {
            throw new IllegalArgumentException(
                    "Los días de baja no pueden ser negativos"
            );
        }

        // Validar que exista un jugador relacionado.
        if (dto.getIdJugador() == null || dto.getIdJugador() <= 0) {
            throw new IllegalArgumentException(
                    "El ID del jugador debe ser mayor a 0"
            );
        }
    }

    private void verificarExistencia(int id) {
        if (!repository.existePorId(id)) {
            throw new ResourceNotFoundException("No existe el registro con ID " + id);
        }
    }

    private void validarRelacionesYDuplicados(ReporteMedicoDTO dto, Integer excluirId) {
        if (!jugadorRepository.existePorId(dto.getIdJugador())) {
            throw new IllegalArgumentException("El jugador indicado no existe");
        }
        if (repository.existeReporte(dto.getDiagnostico().trim(), dto.getIdJugador(), dto.getDiasBaja(), excluirId)) {
            throw new IllegalArgumentException("Ya existe un reporte idéntico para este jugador");
        }
    }
}
