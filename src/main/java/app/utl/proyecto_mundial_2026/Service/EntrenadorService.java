package app.utl.proyecto_mundial_2026.Service;

import app.utl.proyecto_mundial_2026.DTO.EntrenadorDTO;
import app.utl.proyecto_mundial_2026.Entities.EntrenadorEntity;
import app.utl.proyecto_mundial_2026.Repository.EntrenadorRepository;
import app.utl.proyecto_mundial_2026.Repository.SeleccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class EntrenadorService {

    private final EntrenadorRepository repository;
    private final SeleccionRepository seleccionRepository;

    public EntrenadorService(
            EntrenadorRepository repository,
            SeleccionRepository seleccionRepository
    ) {
        this.repository = repository;
        this.seleccionRepository = seleccionRepository;
    }

    // Crear un entrenador.
    public void crear(EntrenadorDTO dto) {

        validarDTO(dto);

        // Comprobar que exista la selección.
        if (!seleccionRepository.existePorId(dto.getIdSeleccion())) {
            throw new IllegalArgumentException(
                    "La selección indicada no existe"
            );
        }

        // Evitar entrenadores con el mismo nombre en la misma selección.
        if (repository.existeNombreEnSeleccion(
                dto.getNombre().trim(),
                dto.getIdSeleccion(),
                0
        )) {
            throw new IllegalArgumentException(
                    "Ya existe un entrenador con ese nombre en esta selección"
            );
        }

        EntrenadorEntity entity = new EntrenadorEntity(
                null,
                dto.getNombre().trim(),
                dto.getRol().trim(),
                dto.getIdSeleccion()
        );

        repository.crear(entity);
    }

    // Listar entrenadores.
    public List<Map<String, Object>> listar() {
        return repository.listar();
    }

    // Actualizar un entrenador.
    public void actualizar(int id, EntrenadorDTO dto) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del entrenador debe ser mayor a 0"
            );
        }

        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No existe un entrenador con ese ID"
            );
        }

        validarDTO(dto);

        if (!seleccionRepository.existePorId(dto.getIdSeleccion())) {
            throw new IllegalArgumentException(
                    "La selección indicada no existe"
            );
        }

        // Excluir el ID actual para evitar falsos duplicados.
        if (repository.existeNombreEnSeleccion(
                dto.getNombre().trim(),
                dto.getIdSeleccion(),
                id
        )) {
            throw new IllegalArgumentException(
                    "Ya existe otro entrenador con ese nombre en esta selección"
            );
        }

        EntrenadorEntity entity = new EntrenadorEntity(
                id,
                dto.getNombre().trim(),
                dto.getRol().trim(),
                dto.getIdSeleccion()
        );

        repository.actualizar(entity);
    }

    // Eliminar un entrenador.
    public void eliminar(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del entrenador debe ser mayor a 0"
            );
        }

        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No existe un entrenador con ese ID"
            );
        }

        repository.eliminar(id);
    }

    // Validar los datos del entrenador.
    private void validarDTO(EntrenadorDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Los datos del entrenador son obligatorios"
            );
        }

        // Validar nombre.
        if (dto.getNombre() == null ||
                dto.getNombre().isBlank()) {

            throw new IllegalArgumentException(
                    "El nombre del entrenador es obligatorio"
            );
        }

        String nombre = dto.getNombre().trim();

        if (!nombre.matches("^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$")) {
            throw new IllegalArgumentException(
                    "El nombre solamente puede contener letras"
            );
        }

        if (nombre.length() > 120) {
            throw new IllegalArgumentException(
                    "El nombre no puede superar los 120 caracteres"
            );
        }

        // Validar rol.
        if (dto.getRol() == null ||
                dto.getRol().isBlank()) {

            throw new IllegalArgumentException(
                    "El rol del entrenador es obligatorio"
            );
        }

        String rol = dto.getRol().trim();

        String[] rolesPermitidos = {
                "Director Técnico",
                "Entrenador de porteros",
                "Preparador físico",
                "Auxiliar técnico"
        };

        boolean rolValido = false;

        for (String permitido : rolesPermitidos) {
            if (rol.equalsIgnoreCase(permitido)) {
                rolValido = true;
                break;
            }
        }

        if (!rolValido) {
            throw new IllegalArgumentException(
                    "El rol debe ser Director Técnico, Entrenador de porteros, Preparador físico o Auxiliar técnico"
            );
        }

        // Validar selección.
        if (dto.getIdSeleccion() == null ||
                dto.getIdSeleccion() <= 0) {

            throw new IllegalArgumentException(
                    "El ID de selección debe ser mayor a 0"
            );
        }
    }
}