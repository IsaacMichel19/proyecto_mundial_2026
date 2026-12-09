package app.utl.proyecto_mundial_2026.dto;

public class EntrenadorDTO {
    private Integer idEntrenador;
    private String nombre;
    private String rol;
    private Integer idSeleccion;

    public EntrenadorDTO() {}

    public Integer getIdEntrenador() { return idEntrenador; }
    public void setIdEntrenador(Integer idEntrenador) { this.idEntrenador = idEntrenador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public Integer getIdSeleccion() { return idSeleccion; }
    public void setIdSeleccion(Integer idSeleccion) { this.idSeleccion = idSeleccion; }
}
