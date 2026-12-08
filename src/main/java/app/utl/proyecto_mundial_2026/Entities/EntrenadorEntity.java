package app.utl.proyecto_mundial_2026.Entities;

public class EntrenadorEntity {
    private Integer idEntrenador;
    private String nombre;
    private String rol;
    private Integer idSeleccion;

    public EntrenadorEntity() {}

    public EntrenadorEntity(Integer idEntrenador, String nombre, String rol, Integer idSeleccion) {
        this.idEntrenador = idEntrenador;
        this.nombre = nombre;
        this.rol = rol;
        this.idSeleccion = idSeleccion;
    }

    public Integer getIdEntrenador() { return idEntrenador; }
    public void setIdEntrenador(Integer idEntrenador) { this.idEntrenador = idEntrenador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public Integer getIdSeleccion() { return idSeleccion; }
    public void setIdSeleccion(Integer idSeleccion) { this.idSeleccion = idSeleccion; }
}
