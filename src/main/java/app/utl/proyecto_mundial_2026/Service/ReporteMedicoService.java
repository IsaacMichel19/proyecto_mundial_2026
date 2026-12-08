package app.utl.proyecto_mundial_2026.Service;

import app.utl.proyecto_mundial_2026.DTO.ReporteMedicoDTO;
import app.utl.proyecto_mundial_2026.Entities.ReporteMedicoEntity;
import app.utl.proyecto_mundial_2026.Repository.ReporteMedicoRepository;
import app.utl.proyecto_mundial_2026.Repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReporteMedicoService {

    private final ReporteMedicoRepository repository;
    private final JugadorRepository jugadorRepository;

    public ReporteMedicoService(
            ReporteMedicoRepository repository,
            JugadorRepository jugadorRepository
    ) {
        this.repository = repository;
        this.jugadorRepository = jugadorRepository;
    }

    // Crear un reporte médico.
    public void crear(ReporteMedicoDTO dto) {

        validarDTO(dto);

        // Comprobar que exista el jugador relacionado.
        if (!jugadorRepository.existePorId(dto.getIdJugador())) {
            throw new IllegalArgumentException(
                    "El jugador indicado no existe"
            );
        }

        ReporteMedicoEntity entity = new ReporteMedicoEntity(
                null,
                dto.getDiagnostico().trim(),
                dto.getDiasBaja(),
                dto.getIdJugador()
        );

        repository.crear(entity);
    }

    // Listar reportes médicos.
    public List<Map<String, Object>> listar() {
        return repository.listar();
    }

    // Actualizar un reporte médico.
    public void actualizar(int id, ReporteMedicoDTO dto) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del reporte debe ser mayor a 0"
            );
        }

        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No existe un reporte médico con ese ID"
            );
        }

        validarDTO(dto);

        if (!jugadorRepository.existePorId(dto.getIdJugador())) {
            throw new IllegalArgumentException(
                    "El jugador indicado no existe"
            );
        }

        ReporteMedicoEntity entity = new ReporteMedicoEntity(
                id,
                dto.getDiagnostico().trim(),
                dto.getDiasBaja(),
                dto.getIdJugador()
        );

        repository.actualizar(entity);
    }

    // Eliminar un reporte médico.
    public void eliminar(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del reporte debe ser mayor a 0"
            );
        }

        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No existe un reporte médico con ese ID"
            );
        }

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

        String diagnostico = dto.getDiagnostico().trim();

        if (diagnostico.length() > 200) {
            throw new IllegalArgumentException(
                    "El diagnóstico no puede superar los 200 caracteres"
            );
        }

        // Validar días de baja.
        if (dto.getDiasBaja() == null ||
                dto.getDiasBaja() < 0) {

            throw new IllegalArgumentException(
                    "Los días de baja no pueden ser negativos"
            );
        }

        // Validar ID del jugador.
        if (dto.getIdJugador() == null ||
                dto.getIdJugador() <= 0) {

            throw new IllegalArgumentException(
                    "El ID del jugador debe ser mayor a 0"
            );
        }
    }
}