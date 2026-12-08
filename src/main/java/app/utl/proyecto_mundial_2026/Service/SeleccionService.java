package app.utl.proyecto_mundial_2026.Service;

import app.utl.proyecto_mundial_2026.DTO.SeleccionDTO;
import app.utl.proyecto_mundial_2026.Entities.SeleccionEntity;
import app.utl.proyecto_mundial_2026.Repository.SeleccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SeleccionService {

    private final SeleccionRepository repository;

    public SeleccionService(SeleccionRepository repository) {
        this.repository = repository;
    }

    // Crear una selección.
    public void crear(SeleccionDTO dto) {

        validarDTO(dto);

        // Evitar selecciones con el mismo nombre.
        if (repository.existeNombre(dto.getNombre().trim(), 0)) {
            throw new IllegalArgumentException(
                    "Ya existe una selección con ese nombre"
            );
        }

        SeleccionEntity entity = new SeleccionEntity(
                null,
                dto.getNombre().trim(),
                dto.getConfederacion().trim(),
                dto.getRankingFifa(),
                dto.getEstadoTorneo() == null ||
                        dto.getEstadoTorneo().isBlank()
                        ? "Clasificado a 16vos"
                        : dto.getEstadoTorneo().trim()
        );

        repository.crear(entity);
    }

    // Listar todas las selecciones.
    public List<Map<String, Object>> listar() {
        return repository.listar();
    }

    // Actualizar una selección.
    public void actualizar(int id, SeleccionDTO dto) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID de selección debe ser mayor a 0"
            );
        }

        // Comprobar que la selección exista.
        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No existe una selección con ese ID"
            );
        }

        validarDTO(dto);

        // Excluir el ID actual para no detectarlo como duplicado.
        if (repository.existeNombre(dto.getNombre().trim(), id)) {
            throw new IllegalArgumentException(
                    "Ya existe otra selección con ese nombre"
            );
        }

        SeleccionEntity entity = new SeleccionEntity(
                id,
                dto.getNombre().trim(),
                dto.getConfederacion().trim(),
                dto.getRankingFifa(),
                dto.getEstadoTorneo() == null ||
                        dto.getEstadoTorneo().isBlank()
                        ? "Clasificado a 16vos"
                        : dto.getEstadoTorneo().trim()
        );

        repository.actualizar(entity);
    }

    // Eliminar una selección.
    public void eliminar(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID de selección debe ser mayor a 0"
            );
        }

        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No existe una selección con ese ID"
            );
        }

        repository.eliminar(id);
    }

    // Validar los datos recibidos.
    private void validarDTO(SeleccionDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Los datos de la selección son obligatorios"
            );
        }

        // Validar nombre.
        if (dto.getNombre() == null ||
                dto.getNombre().isBlank()) {

            throw new IllegalArgumentException(
                    "El nombre de la selección es obligatorio"
            );
        }

        String nombre = dto.getNombre().trim();

        if (!nombre.matches("^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$")) {
            throw new IllegalArgumentException(
                    "El nombre solamente puede contener letras, espacios y guiones"
            );
        }

        if (nombre.length() > 100) {
            throw new IllegalArgumentException(
                    "El nombre no puede superar los 100 caracteres"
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
                    "La confederación solamente puede contener letras"
            );
        }

        if (confederacion.length() > 50) {
            throw new IllegalArgumentException(
                    "La confederación no puede superar los 50 caracteres"
            );
        }

        // Validar ranking FIFA.
        if (dto.getRankingFifa() == null ||
                dto.getRankingFifa() <= 0) {

            throw new IllegalArgumentException(
                    "El ranking FIFA debe ser mayor a 0"
            );
        }

        // Validar estado del torneo.
        if (dto.getEstadoTorneo() != null &&
                dto.getEstadoTorneo().length() > 60) {

            throw new IllegalArgumentException(
                    "El estado del torneo no puede superar los 60 caracteres"
            );
        }
    }
}