
package app.utl.proyecto_mundial_2026.service;

import app.utl.proyecto_mundial_2026.dto.JugadorDTO;
import app.utl.proyecto_mundial_2026.entity.JugadorEntity;
import app.utl.proyecto_mundial_2026.repository.JugadorRepository;
import app.utl.proyecto_mundial_2026.repository.SeleccionRepository;
import org.springframework.stereotype.Service;
import app.utl.proyecto_mundial_2026.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Map;

@Service
public class JugadorService {

    private final JugadorRepository repository;
    private final SeleccionRepository seleccionRepository;

    // Inyección de dependencias mediante constructor.
    public JugadorService(JugadorRepository repository, SeleccionRepository seleccionRepository) {
        this.repository = repository;
        this.seleccionRepository = seleccionRepository;
    }

    // Registrar un jugador después de validar sus datos.
    public void crear(JugadorDTO dto) {
        validarDTO(dto);
        validarRelacionesYDuplicados(dto, null);

        JugadorEntity entity = new JugadorEntity(
                null,
                dto.getNombre().trim(),
                dto.getDorsal(),
                dto.getPosicion().trim(),
                dto.getIdSeleccion()
        );

        repository.crear(entity);
    }

    // Consultar todos los jugadores.
    public List<Map<String, Object>> listar() {
        return repository.listar();
    }

    // Actualizar un jugador existente.
    public void actualizar(int id, JugadorDTO dto) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del jugador debe ser mayor a 0"
            );
        }

        verificarExistencia(id);
        validarDTO(dto);
        validarRelacionesYDuplicados(dto, id);

        JugadorEntity entity = new JugadorEntity(
                id,
                dto.getNombre().trim(),
                dto.getDorsal(),
                dto.getPosicion().trim(),
                dto.getIdSeleccion()
        );

        repository.actualizar(entity);
    }

    // Eliminar un jugador por su ID.
    public void eliminar(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del jugador debe ser mayor a 0"
            );
        }

        verificarExistencia(id);
        repository.eliminar(id);
    }

    // Validar los datos recibidos del jugador.
    private void validarDTO(JugadorDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Los datos del jugador son obligatorios"
            );
        }

        // Validar nombre.
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre del jugador es obligatorio"
            );
        }

        String nombre = dto.getNombre().trim();

        if (!nombre.matches("^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$")) {
            throw new IllegalArgumentException(
                    "El nombre del jugador debe contener solamente letras"
            );
        }

        // Validar dorsal entre 1 y 99.
        if (dto.getDorsal() == null ||
                dto.getDorsal() < 1 ||
                dto.getDorsal() > 99) {

            throw new IllegalArgumentException(
                    "El dorsal debe estar entre 1 y 99"
            );
        }

        // Validar posición.
        if (dto.getPosicion() == null || dto.getPosicion().isBlank()) {
            throw new IllegalArgumentException(
                    "La posición del jugador es obligatoria"
            );
        }

        String posicion = dto.getPosicion().trim();

        if (!posicion.matches("^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$")) {
            throw new IllegalArgumentException(
                    "La posición debe contener solamente letras"
            );
        }

        // Validar selección relacionada.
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

    private void validarRelacionesYDuplicados(JugadorDTO dto, Integer excluirId) {
        if (!seleccionRepository.existePorId(dto.getIdSeleccion())) {
            throw new IllegalArgumentException("La selección indicada no existe");
        }
        if (repository.existeNombreEnSeleccion(dto.getNombre().trim(), dto.getIdSeleccion(), excluirId)) {
            throw new IllegalArgumentException("Ya existe un jugador con ese nombre en esta selección");
        }
        if (repository.existeDorsalEnSeleccion(dto.getDorsal(), dto.getIdSeleccion(), excluirId)) {
            throw new IllegalArgumentException("Ese dorsal ya está ocupado en esta selección");
        }
    }
}
