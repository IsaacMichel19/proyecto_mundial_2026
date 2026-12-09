package app.utl.proyecto_mundial_2026.entity;

public class EstadioEntity {

    private Integer idEstadio;
    private String nombre;
    private Integer capacidad;
    private Integer idCiudad;

    public EstadioEntity() {
    }

    public EstadioEntity(Integer idEstadio, String nombre, Integer capacidad, Integer idCiudad) {
        this.idEstadio = idEstadio;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.idCiudad = idCiudad;
    }

    public Integer getIdEstadio() {
        return idEstadio;
    }

    public void setIdEstadio(Integer idEstadio) {
        this.idEstadio = idEstadio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public Integer getIdCiudad() {
        return idCiudad;
    }

    public void setIdCiudad(Integer idCiudad) {
        this.idCiudad = idCiudad;
    }
}