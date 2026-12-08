package app.utl.proyecto_mundial_2026.dto;

public class JugadorDTO {
    private Integer idJugador;
    private String nombre;
    private Integer dorsal;
    private String posicion;
    private Integer idSeleccion;

    public JugadorDTO() {}

    public Integer getIdJugador() { return idJugador; }
    public void setIdJugador(Integer idJugador) { this.idJugador = idJugador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getDorsal() { return dorsal; }
    public void setDorsal(Integer dorsal) { this.dorsal = dorsal; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public Integer getIdSeleccion() { return idSeleccion; }
    public void setIdSeleccion(Integer idSeleccion) { this.idSeleccion = idSeleccion; }
}
