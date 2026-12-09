
package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.SeleccionDTO;
import app.utl.proyecto_mundial_2026.entity.SeleccionEntity;
import app.utl.proyecto_mundial_2026.repository.SeleccionRepository;
import org.springframework.stereotype.Service;
import app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Map;

@Service
public class SeleccionService {

    private final SeleccionRepository repository;

    // Inyección de dependencias mediante constructor.
    public SeleccionService(SeleccionRepository repository) {
        this.repository = repository;
    }

    // Registrar una selección después de validar sus datos.
    public void crear(SeleccionDTO dto) {
        validarDTO(dto);
        validarRelacionesYDuplicados(dto, null);

        SeleccionEntity entity = new SeleccionEntity(
                null,
                dto.getNombre().trim(),
                dto.getConfederacion().trim(),
                dto.getRankingFifa(),
                dto.getEstadoTorneo() != null
                        ? dto.getEstadoTorneo().trim()
                        : "Clasificado a 16vos"
        );

        repository.crear(entity);
    }

    // Consultar todas las selecciones.
    public List<Map<String, Object>> listar() {
        return repository.listar();
    }

    // Actualizar una selección existente.
    public void actualizar(int id, SeleccionDTO dto) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID de selección debe ser mayor a 0"
            );
        }

        verificarExistencia(id);
        validarDTO(dto);
        validarRelacionesYDuplicados(dto, id);

        SeleccionEntity entity = new SeleccionEntity(
                id,
                dto.getNombre().trim(),
                dto.getConfederacion().trim(),
                dto.getRankingFifa(),
                dto.getEstadoTorneo() != null
                        ? dto.getEstadoTorneo().trim()
                        : repository.obtenerEstado(id)
        );

        repository.actualizar(entity);
    }

    // Eliminar una selección por su ID.
    public void eliminar(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID de selección debe ser mayor a 0"
            );
        }

        verificarExistencia(id);
        repository.eliminar(id);
    }

    // Validar los datos de la selección.
    private void validarDTO(SeleccionDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Los datos de la selección son obligatorios"
            );
        }

        // Validar nombre.
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre de la selección es obligatorio"
            );
        }

        String nombre = dto.getNombre().trim();

        if (!nombre.matches("^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$")) {
            throw new IllegalArgumentException(
                    "El nombre de la selección debe contener solamente letras"
            );
        }

        // Validar confederación.
        if (dto.getConfederacion() == null ||
                dto.getConfederacion().isBlank()) {

            throw new IllegalArgumentException(
                    "La confederación es obligatoria"
            );
        }

        String confederacion = dto.getConfederacion().trim();

        if (!confederacion.matches("^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$")) {
            throw new IllegalArgumentException(
                    "La confederación debe contener solamente letras"
            );
        }

        // Validar ranking FIFA.
        if (dto.getRankingFifa() == null || dto.getRankingFifa() <= 0) {
            throw new IllegalArgumentException(
                    "El ranking FIFA debe ser mayor a 0"
            );
        }
    }

    private void verificarExistencia(int id) {
        if (!repository.existePorId(id)) {
            throw new ResourceNotFoundException("No existe el registro con ID " + id);
        }
    }

    private void validarRelacionesYDuplicados(SeleccionDTO dto, Integer excluirId) {
        if (repository.existeNombre(dto.getNombre().trim(), excluirId)) {
            throw new IllegalArgumentException("Ya existe una selección con ese nombre");
        }
    }
}
