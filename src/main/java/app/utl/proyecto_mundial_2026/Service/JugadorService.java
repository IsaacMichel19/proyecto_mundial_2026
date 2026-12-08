package app.utl.proyecto_mundial_2026.Service;

import app.utl.proyecto_mundial_2026.DTO.JugadorDTO;
import app.utl.proyecto_mundial_2026.Entities.JugadorEntity;
import app.utl.proyecto_mundial_2026.Repository.JugadorRepository;
import app.utl.proyecto_mundial_2026.Repository.SeleccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class JugadorService {

    private final JugadorRepository repository;
    private final SeleccionRepository seleccionRepository;

    public JugadorService(
            JugadorRepository repository,
            SeleccionRepository seleccionRepository
    ) {
        this.repository = repository;
        this.seleccionRepository = seleccionRepository;
    }

    // Crear un jugador.
    public void crear(JugadorDTO dto) {

        validarDTO(dto);

        // Comprobar que exista la selección.
        if (!seleccionRepository.existePorId(dto.getIdSeleccion())) {
            throw new IllegalArgumentException(
                    "La selección indicada no existe"
            );
        }

        // Evitar nombres repetidos dentro de una selección.
        if (repository.existeNombreEnSeleccion(
                dto.getNombre().trim(),
                dto.getIdSeleccion(),
                0
        )) {
            throw new IllegalArgumentException(
                    "Ya existe un jugador con ese nombre en esta selección"
            );
        }

        // Evitar dorsales repetidos dentro de una selección.
        if (repository.existeDorsalEnSeleccion(
                dto.getDorsal(),
                dto.getIdSeleccion(),
                0
        )) {
            throw new IllegalArgumentException(
                    "Ese dorsal ya está ocupado en esta selección"
            );
        }

        JugadorEntity entity = new JugadorEntity(
                null,
                dto.getNombre().trim(),
                dto.getDorsal(),
                dto.getPosicion().trim(),
                dto.getIdSeleccion()
        );

        repository.crear(entity);
    }

    // Listar jugadores.
    public List<Map<String, Object>> listar() {
        return repository.listar();
    }

    // Actualizar un jugador.
    public void actualizar(int id, JugadorDTO dto) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del jugador debe ser mayor a 0"
            );
        }

        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No existe un jugador con ese ID"
            );
        }

        validarDTO(dto);

        if (!seleccionRepository.existePorId(dto.getIdSeleccion())) {
            throw new IllegalArgumentException(
                    "La selección indicada no existe"
            );
        }

        // Excluir el jugador actual de la búsqueda de duplicados.
        if (repository.existeNombreEnSeleccion(
                dto.getNombre().trim(),
                dto.getIdSeleccion(),
                id
        )) {
            throw new IllegalArgumentException(
                    "Ya existe otro jugador con ese nombre en esta selección"
            );
        }

        if (repository.existeDorsalEnSeleccion(
                dto.getDorsal(),
                dto.getIdSeleccion(),
                id
        )) {
            throw new IllegalArgumentException(
                    "Ese dorsal ya está ocupado en esta selección"
            );
        }

        JugadorEntity entity = new JugadorEntity(
                id,
                dto.getNombre().trim(),
                dto.getDorsal(),
                dto.getPosicion().trim(),
                dto.getIdSeleccion()
        );

        repository.actualizar(entity);
    }

    // Eliminar un jugador.
    public void eliminar(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del jugador debe ser mayor a 0"
            );
        }

        if (!repository.existePorId(id)) {
            throw new IllegalArgumentException(
                    "No existe un jugador con ese ID"
            );
        }

        repository.eliminar(id);
    }

    // Validar los datos del jugador.
    private void validarDTO(JugadorDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Los datos del jugador son obligatorios"
            );
        }

        // Validar nombre.
        if (dto.getNombre() == null ||
                dto.getNombre().isBlank()) {

            throw new IllegalArgumentException(
                    "El nombre del jugador es obligatorio"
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

        // Validar dorsal.
        if (dto.getDorsal() == null ||
                dto.getDorsal() < 1 ||
                dto.getDorsal() > 99) {

            throw new IllegalArgumentException(
                    "El dorsal debe estar entre 1 y 99"
            );
        }

        // Validar posición.
        if (dto.getPosicion() == null ||
                dto.getPosicion().isBlank()) {

            throw new IllegalArgumentException(
                    "La posición del jugador es obligatoria"
            );
        }

        String posicion = dto.getPosicion().trim();

        String[] posicionesPermitidas = {
                "Portero",
                "Defensa",
                "Centrocampista",
                "Delantero"
        };

        boolean posicionValida = false;

        for (String permitida : posicionesPermitidas) {
            if (posicion.equalsIgnoreCase(permitida)) {
                posicionValida = true;
                break;
            }
        }

        if (!posicionValida) {
            throw new IllegalArgumentException(
                    "La posición debe ser Portero, Defensa, Centrocampista o Delantero"
            );
        }

        // Validar ID de selección.
        if (dto.getIdSeleccion() == null ||
                dto.getIdSeleccion() <= 0) {

            throw new IllegalArgumentException(
                    "El ID de selección debe ser mayor a 0"
            );
        }
    }
}