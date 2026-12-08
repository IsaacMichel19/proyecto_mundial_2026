
package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.EntrenadorDTO;
import app.utl.proyecto_mundial_2026.entity.EntrenadorEntity;
import app.utl.proyecto_mundial_2026.repository.EntrenadorRepository;
import app.utl.proyecto_mundial_2026.repository.SeleccionRepository;
import org.springframework.stereotype.Service;
import app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Map;

@Service
public class EntrenadorService {

    private final EntrenadorRepository repository;
    private final SeleccionRepository seleccionRepository;

    // Inyección de dependencias mediante constructor.
    public EntrenadorService(EntrenadorRepository repository, SeleccionRepository seleccionRepository) {
        this.repository = repository;
        this.seleccionRepository = seleccionRepository;
    }

    // Registrar un entrenador después de validar sus datos.
    public void crear(EntrenadorDTO dto) {
        validarDTO(dto);
        validarRelacionesYDuplicados(dto, null);

        EntrenadorEntity entity = new EntrenadorEntity(
                null,
                dto.getNombre().trim(),
                dto.getRol().trim(),
                dto.getIdSeleccion()
        );

        repository.crear(entity);
    }

    // Consultar todos los entrenadores.
    public List<Map<String, Object>> listar() {
        return repository.listar();
    }

    // Actualizar un entrenador existente.
    public void actualizar(int id, EntrenadorDTO dto) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del entrenador debe ser mayor a 0"
            );
        }

        verificarExistencia(id);
        validarDTO(dto);
        validarRelacionesYDuplicados(dto, id);

        EntrenadorEntity entity = new EntrenadorEntity(
                id,
                dto.getNombre().trim(),
                dto.getRol().trim(),
                dto.getIdSeleccion()
        );

        repository.actualizar(entity);
    }

    // Eliminar un entrenador por su ID.
    public void eliminar(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del entrenador debe ser mayor a 0"
            );
        }

        verificarExistencia(id);
        repository.eliminar(id);
    }

    // Validar que los datos del entrenador sean correctos.
    private void validarDTO(EntrenadorDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Los datos del entrenador son obligatorios"
            );
        }

        // Validar nombre.
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre del entrenador es obligatorio"
            );
        }

        String nombre = dto.getNombre().trim();

        if (!nombre.matches("^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$")) {
            throw new IllegalArgumentException(
                    "El nombre del entrenador debe contener solamente letras"
            );
        }

        // Validar rol.
        if (dto.getRol() == null || dto.getRol().isBlank()) {
            throw new IllegalArgumentException(
                    "El rol del entrenador es obligatorio"
            );
        }

        String rol = dto.getRol().trim();

        if (!rol.matches("^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$")) {
            throw new IllegalArgumentException(
                    "El rol debe contener solamente letras"
            );
        }

        // Validar que exista una selección relacionada.
        if (dto.getIdSeleccion() == null || dto.getIdSeleccion() <= 0) {
            throw new IllegalArgumentException(
                    "El ID de selección debe ser mayor a 0"
            );
        }
    }

    private void verificarExistencia(int id) {
        if (!repository.existePorId(id)) {
            throw new ResourceNotFoundException("No existe el registro con ID " + id);
        }
    }

    private void validarRelacionesYDuplicados(EntrenadorDTO dto, Integer excluirId) {
        if (!seleccionRepository.existePorId(dto.getIdSeleccion())) {
            throw new IllegalArgumentException("La selección indicada no existe");
        }
        if (repository.existeNombreEnSeleccion(dto.getNombre().trim(), dto.getIdSeleccion(), excluirId)) {
            throw new IllegalArgumentException("Ya existe un entrenador con ese nombre en esta selección");
        }
    }
}
